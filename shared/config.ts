import { readFileSync } from 'node:fs'
import { fileURLToPath } from 'node:url'
import { defineConfig, type DefaultTheme } from 'vitepress'
import rtlcss from 'postcss-rtlcss'
import { fences } from './fences'
import { skillLinks } from './skills'

export type Entry = string | { text: string; items: Entry[] }

export interface Book {
  slug: string
  title: string
  description: string
  start: string
  course?: false
  contents: Entry[]
}

const author = 'ایمان صالحی'

const series = [
  { slug: 'java-oop-book', title: 'شی‌گرایی با جاوا' },
  { slug: 'data-structures-book', title: 'ساختمان داده‌ها' },
  { slug: 'algorithm-design-book', title: 'طراحی الگوریتم‌ها' },
  { slug: 'companion-book', title: 'کتاب همراه' }
]

const sitePath = process.env.BASE_PATH ?? ''

const repository = process.env.GITHUB_REPOSITORY

const course: DefaultTheme.NavItemWithLink[] = [
  { text: 'معرفی درس', link: '/course/' },
  { text: 'برنامه‌ی هفتگی', link: '/course/schedule' },
  { text: 'تمرین‌ها', link: '/course/exercises' },
  { text: 'پروژه و ارزشیابی', link: '/course/project' },
  { text: 'منابع', link: '/course/references' }
]

export function defineBook(book: Book, docs: URL) {
  const base = `${sitePath}/${book.slug}/`

  function pageTitle(path: string): string {
    const file = fileURLToPath(new URL(`${path}.md`, docs))
    const heading = readFileSync(file, 'utf8').match(/^# (.+)$/m)
    if (!heading) throw new Error(`${file}: تیتر اول (# ...) پیدا نشد`)
    return heading[1].trim()
  }

  function toSidebar(entry: Entry): DefaultTheme.SidebarItem {
    return typeof entry === 'string'
      ? { text: pageTitle(entry), link: `/${entry}` }
      : { text: entry.text, collapsed: false, items: entry.items.map(toSidebar) }
  }

  return defineConfig({
    lang: 'fa-IR',
    dir: 'rtl',
    title: book.title,
    description: book.description,
    base,
    head: [
      ['link', { rel: 'icon', type: 'image/svg+xml', href: `${base}favicon.svg` }],
      ['meta', { name: 'author', content: author }]
    ],
    cleanUrls: true,

    markdown: {
      math: true,
      lineNumbers: true,
      config: (md) => {
        fences(md)
        skillLinks(md, `${sitePath}/companion-book/`)
      },
      container: {
        tipLabel: 'نکته',
        infoLabel: 'اطلاعات',
        warningLabel: 'توجه',
        dangerLabel: 'دام رایج',
        detailsLabel: 'پاسخ'
      }
    },

    vite: {
      css: {
        postcss: {
          plugins: [
            rtlcss({ ltrPrefix: ':where([dir="ltr"])', rtlPrefix: ':where([dir="rtl"])' })
          ]
        }
      }
    },

    themeConfig: {
      nav: [
        { text: 'شروع مطالعه', link: `/${book.start}` },
        ...(book.course === false ? [] : [{ text: 'طرح درس', items: course }]),
        {
          text: 'کتاب‌های مجموعه',
          items: [{ slug: '', title: 'صفحه‌ی اصلی مجموعه' }, ...series].map((b) => ({
            text: b.title,
            link: `/../${b.slug && `${b.slug}/`}`,
            target: '_self'
          }))
        }
      ],
      sidebar: [
        ...(book.course === false ? [] : [{ text: 'درباره‌ی درس', collapsed: true, items: course }]),
        ...book.contents.map(toSidebar)
      ],
      outline: { level: [2, 3], label: 'در این صفحه' },
      docFooter: { prev: 'صفحه‌ی قبل', next: 'صفحه‌ی بعد' },
      ...(repository && {
        socialLinks: [{ icon: 'github', link: `https://github.com/${repository}` }]
      }),
      darkModeSwitchLabel: 'ظاهر',
      lightModeSwitchTitle: 'حالت روشن',
      darkModeSwitchTitle: 'حالت تیره',
      sidebarMenuLabel: 'فهرست',
      returnToTopLabel: 'بازگشت به بالا',
      skipToContentLabel: 'رفتن به متن',
      notFound: {
        title: 'صفحه پیدا نشد',
        quote: 'این نشانی در کتاب وجود ندارد.',
        linkLabel: 'رفتن به صفحه‌ی اصلی',
        linkText: 'صفحه‌ی اصلی'
      },
      search: {
        provider: 'local',
        options: {
          miniSearch: {
            options: {
              tokenize: (text: string) => text.split(/[\n\r\p{Z}\p{P}‌]+/u),
              processTerm: (term: string) =>
                term
                  .toLowerCase()
                  .replace(/ي/g, 'ی')
                  .replace(/ك/g, 'ک')
                  .replace(/[ً-ْ]/g, '')
            }
          },
          translations: {
            button: { buttonText: 'جست‌وجو', buttonAriaLabel: 'جست‌وجو' },
            modal: {
              displayDetails: 'نمایش جزئیات',
              resetButtonTitle: 'پاک کردن',
              backButtonTitle: 'بستن',
              noResultsText: 'نتیجه‌ای پیدا نشد برای',
              footer: { selectText: 'انتخاب', navigateText: 'حرکت', closeText: 'بستن' }
            }
          }
        }
      }
    }
  })
}

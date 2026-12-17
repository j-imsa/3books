import type { Book } from '../../../shared/config'

export const book: Book = {
  slug: 'companion-book',
  title: 'کتاب همراه',
  description: 'آموزش پیوسته‌ی گیت، UML، تست، همروندی و ابزارهای دیگر سه درس',
  start: 'topics/git',
  course: false,
  contents: [
    {
      text: 'ابزار روزانه',
      items: [
        'topics/git',
        'topics/terminal',
        'topics/intellij',
        'topics/maven'
      ]
    },
    {
      text: 'کیفیت و طراحی',
      items: [
        'topics/testing',
        'topics/uml',
        'topics/clean-code',
        'topics/design-patterns'
      ]
    },
    {
      text: 'پشت صحنه',
      items: [
        'topics/concurrency',
        'topics/database',
        'topics/files-network',
        'topics/performance'
      ]
    },
    {
      text: 'حل مسئله و ارائه',
      items: [
        'topics/problem-solving',
        'topics/writing'
      ]
    }
  ]
}

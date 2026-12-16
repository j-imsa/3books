import type { Book } from '../../../shared/config'

export const book: Book = {
  slug: 'algorithm-design-book',
  title: 'طراحی الگوریتم‌ها',
  description: 'کتاب درس طراحی الگوریتم‌ها',
  start: 'chapters/01-correctness',
  contents: [
    {
      text: 'بخش اول: مبانی و ابزارهای تحلیل',
      items: [
        'chapters/01-correctness',
        'chapters/02-growth',
        'chapters/03-recurrences',
        'chapters/04-probabilistic-analysis'
      ]
    },
    {
      text: 'بخش دوم: تقسیم و حل',
      items: [
        'chapters/05-divide-conquer',
        'chapters/06-quicksort-lower-bound',
        'chapters/07-order-statistics'
      ]
    },
    {
      text: 'بخش سوم: برنامه‌نویسی پویا و روش حریصانه',
      items: [
        'chapters/08-dp-principles',
        'chapters/09-dp-applications',
        'chapters/10-greedy'
      ]
    },
    {
      text: 'بخش چهارم: جست‌وجو در فضای حالت',
      items: [
        'chapters/11-backtracking',
        'chapters/12-branch-bound'
      ]
    },
    {
      text: 'بخش پنجم: الگوریتم‌های گراف',
      items: [
        'chapters/13-dfs-applications',
        'chapters/14-mst',
        'chapters/15-single-source-paths',
        'chapters/16-all-pairs-paths',
        'chapters/17-max-flow'
      ]
    },
    {
      text: 'بخش ششم: پیچیدگی محاسباتی و فراتر از آن',
      items: [
        'chapters/18-np-completeness',
        'chapters/19-approximation',
        'chapters/20-string-matching',
        'chapters/21-amortized-analysis'
      ]
    },
    {
      text: 'پیوست‌ها',
      items: [
        'appendix/a-math',
        'appendix/b-recurrences',
        'appendix/c-glossary'
      ]
    }
  ]
}

import type { Book } from '../../../shared/config'

export const book: Book = {
  slug: 'data-structures-book',
  title: 'ساختمان داده‌ها',
  description: 'کتاب درس ساختمان داده‌ها و پیاده‌سازی با جاوا',
  start: 'chapters/01-java-for-ds',
  contents: [
    {
      text: 'بخش اول: مرور برنامه‌سازی پیشرفته برای ساختمان داده',
      items: [
        'chapters/01-java-for-ds',
        'chapters/02-adt',
        'chapters/03-recursion'
      ]
    },
    {
      text: 'بخش دوم: تحلیل',
      items: [
        'chapters/04-complexity',
        'chapters/05-recursive-analysis'
      ]
    },
    {
      text: 'بخش سوم: ساختمان داده‌ها و پیاده‌سازی',
      items: [
        {
          text: 'الف) ساختمان‌های خطی',
          items: [
            'chapters/06-arrays',
            'chapters/07-linked-lists',
            'chapters/08-stacks-queues'
          ]
        },
        {
          text: 'ب) درخت‌ها',
          items: [
            'chapters/09-trees',
            'chapters/10-heaps',
            'chapters/11-bst',
            'chapters/12-balanced-trees',
            'chapters/13-multiway-trees-tries'
          ]
        },
        {
          text: 'ج) نگاشت و مجموعه',
          items: [
            'chapters/14-hashing',
            'chapters/15-disjoint-sets'
          ]
        },
        {
          text: 'د) گراف',
          items: [
            'chapters/16-graphs'
          ]
        },
        {
          text: 'هـ) مرتب‌سازی و جست‌وجو',
          items: [
            'chapters/17-sorting',
            'chapters/18-searching'
          ]
        }
      ]
    },
    {
      text: 'پیوست‌ها',
      items: [
        'appendix/a-math',
        'appendix/b-source-map'
      ]
    }
  ]
}

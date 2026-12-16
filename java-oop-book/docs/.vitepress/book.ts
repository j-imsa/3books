import type { Book } from '../../../shared/config'

export const book: Book = {
  slug: 'java-oop-book',
  title: 'شی‌گرایی با جاوا',
  description: 'کتاب درس برنامه‌سازی پیشرفته: شی‌گرایی با جاوا',
  start: 'chapters/01-software-engineering',
  contents: [
    {
      text: 'بخش اول: شروع راه',
      items: [
        'chapters/01-software-engineering',
        'chapters/02-toolbox',
        'chapters/03-java-basics',
        'chapters/04-problem-solving'
      ]
    },
    {
      text: 'بخش دوم: تفکر شی‌گرا',
      items: [
        'chapters/05-why-oop',
        'chapters/06-classes-objects',
        'chapters/07-inheritance-polymorphism',
        'chapters/08-interfaces-composition',
        'chapters/09-exceptions',
        'chapters/10-generics-collections',
        'chapters/11-functional',
        'chapters/12-files-io',
        'chapters/13-testing',
        'chapters/14-design-principles',
        'chapters/15-design-patterns'
      ]
    },
    {
      text: 'بخش سوم: پروژه‌ی جامع، ساخت بازی با JavaFX',
      items: [
        'chapters/16-javafx-basics',
        'chapters/17-game-design',
        'chapters/18-game-loop',
        'chapters/19-concurrency',
        'chapters/20-database',
        'chapters/21-networking',
        'chapters/22-release'
      ]
    }
  ]
}

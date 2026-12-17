# ۷. وراثت و چندریختی

در این فصل:

- [وراثت](#وراثت)
- [override](#override)
- [چندریختی](#چندریختی)
- [super](#super)
- [کلاس انتزاعی](#کلاس-انتزاعی)
- [متدهای کلاس Object](#متدهای-کلاس-object)
- [دعوای قدیمی: وراثت خوب است یا بد؟](#inheritance-debate)
- [کارگاه: شب اول](#کارگاه-شب-اول)

## این کجا به درد می‌خورد؟

ماینکرفت را با جاوا نوشته‌اند. وقتی یک کریپر پشت سرتان هیس می‌کند، یک شیء جاوا دارد یکی از متدهایش را اجرا می‌کند. کلاس آن شیء `Creeper` نام دارد و تعریفش تقریباً این‌طور شروع می‌شود: `class Creeper extends Monster`. کلاس `Monster` هم خودش از کلاس دیگری ساخته شده است و این زنجیره تا `Entity` بالا می‌رود ([Javadoc کلاس Creeper](https://nekoyue.github.io/ForgeJavaDocs-NG/javadoc/1.21.x-neoforge/net/minecraft/world/entity/monster/Creeper.html)):

```mermaid
classDiagram
  direction LR
  Entity <|-- LivingEntity
  LivingEntity <|-- Mob
  LivingEntity <|-- Player
  Mob <|-- PathfinderMob
  PathfinderMob <|-- Monster
  Monster <|-- Creeper
  Monster <|-- Zombie
```

هر حلقه‌ی این زنجیره چیزی اضافه می‌کند. `Entity` هر چیزی است که در دنیای بازی جا و حرکت دارد، حتی تیری که در هواست. `LivingEntity` جان دارد و می‌میرد. `Mob` خودش تصمیم می‌گیرد چه کار کند. وقتی برنامه‌نویس بازی به `Creeper` می‌رسد، راه رفتن، افتادن، آتش گرفتن و مردن از قبل نوشته شده و فقط منفجر شدن مانده است.

::: info خبر
کد ماینکرفت سال‌ها عمداً ناخوانا منتشر می‌شد و نام کلاس‌ها و متدها در آن به هم ریخته بود. شرکت سازنده‌ی بازی در ۷ آبان ۱۴۰۴ (۲۹ اکتبر ۲۰۲۵) [اعلام کرد](https://www.minecraft.net/en-us/article/removing-obfuscation-in-java-edition) که این کار را کنار می‌گذارد و نسخه‌های بعدی با نام‌های اصلی منتشر می‌شوند. یعنی با چیزهایی که در این فصل یاد می‌گیرید می‌توانید ساختار کلاس‌های یکی از پرفروش‌ترین بازی‌های دنیا را در IntelliJ باز کنید و بفهمید.
:::

در این فصل یک بازی کوچک کنسولی به نام «شب اول» می‌سازیم که همین ایده را دارد: چند هیولا، یک بازیکن و شبی که باید به صبح برسد. کد بازی مال خودمان است و از کد ماینکرفت چیزی در آن نیست.

::: tip پیش از شروع
این فصل فرض می‌کند کلاس، سازنده، `private`، `ArrayList` و `record` را از [فصل ۶](./06-classes-objects) بلدید و این کارها برایتان عادی است. هر کدام را بلد نیستید، همان بخش را بخوانید و برگردید:

- [](skill:M1)
- [](skill:G5)
- [](skill:T2)
- [](skill:U2)
- [](skill:I2)
:::

چهار چیز تازه هم کنار درس یاد می‌گیرید: حل تداخل در گیت، پیکان وراثت در UML، تست به‌عنوان صورت مسئله، و اولین الگوی طراحی‌تان.

همه‌ی کدهای فصل کامل‌اند و اجرا شده‌اند. کپی کنید و در پروژه‌تان بچسبانید، یا همه را یک‌جا از [پوشه‌ی ch07 مخزن کتاب](https://github.com/j-imsa/3books/tree/main/java-oop-book/code/src/main/java/ch07) بردارید.

## وراثت

### مشکل: یک باگ در دو جا

برنامه‌نویسی زامبی را نوشت. بعد اسکلت لازم شد، پس کد زامبی را کپی کرد و نامش را عوض کرد. یک هفته بعد کسی دید جان زامبی منفی می‌شود و درستش کرد. اسکلت یادش رفت:

<<< @/../code/src/main/java/ch07/copypaste/CopyPasteDemo.java

```text
Zombie health:   0
Skeleton health: -35
```

هیولایی با ۳۵- جان داریم. حالا فرض کنید به‌جای دو کلاس، هشتاد کلاس هیولا دارید و هر اصلاح را باید هشتاد بار انجام دهید.

### مفهوم چیست؟

زامبی و اسکلت هر دو **هیولا** هستند. جان دارند و ضربه می‌خورند. این بخش مشترک را یک بار در کلاسی به نام `Mob` می‌نویسیم و به جاوا می‌گوییم زامبی نوعی هیولاست.

به این رابطه **وراثت** (inheritance) می‌گویند. کلاس بالایی **ابرکلاس** (superclass) یا کلاس والد است و کلاس پایینی **زیرکلاس** (subclass) یا کلاس فرزند. زیرکلاس فیلدها و متدهای ابرکلاس را دارد و می‌تواند چیزهای خودش را هم اضافه کند.

آزمون ساده‌ای هم دارد: جمله‌ی «هر X یک Y است» باید درست باشد. هر زامبی یک هیولاست، پس وراثت معنی دارد. هر بازیکن یک شمشیر است؟ نه. بازیکن شمشیر **دارد** و جای شمشیر یک فیلد است.

### در جاوا چطور پیاده می‌شود؟

با کلمه‌ی `extends`:

<<< @/../code/src/main/java/ch07/firststep/FirstInheritance.java

```text
Zombie health:   0
Skeleton health: 0
Skeleton arrows: 3
```

در کلاس `Zombie` متد `takeDamage` نوشته نشده، ولی `zombie.takeDamage(50)` کار می‌کند. کد ضربه خوردن فقط یک جا هست، پس باگ آن هم فقط یک جا می‌تواند باشد. خط `super(20)` سازنده‌ی `Mob` را صدا می‌زند و در [بخش super](#super) به آن می‌رسیم.

این رابطه در UML پیکان خودش را دارد. سر پیکان مثلث توخالی است و همیشه از فرزند به **والد** اشاره می‌کند ([](skill:U3)):

```mermaid
classDiagram
  class Mob {
    -int health
    ~takeDamage(int amount) void
    ~getHealth() int
  }
  class Zombie
  class Skeleton {
    -int arrows
    ~getArrows() int
  }
  Mob <|-- Zombie
  Mob <|-- Skeleton
```

چند قاعده که از همین حالا لازم دارید:

- هر کلاس فقط یک ابرکلاس مستقیم دارد. `class Zombie extends Mob, Monster` در جاوا خطاست.
- اگر `extends` ننویسید، ابرکلاس شما `Object` است. پس همه‌ی کلاس‌های جاوا بالاخره به `Object` می‌رسند.
- سازنده‌ها به ارث نمی‌رسند.

::: danger
شیء `Zombie` فیلد `health` را در حافظه دارد، ولی چون این فیلد `private` است، کد داخل کلاس `Zombie` نمی‌تواند مستقیم به آن دست بزند:

```text
error: health has private access in Mob
        health = 20;
        ^
```

اولین فکری که به ذهن می‌رسد `protected` کردن فیلد است. این کار را نکنید. اگر `health` را همه بتوانند عوض کنند، یکی از زیرکلاس‌ها بالاخره آن را منفی می‌کند و برمی‌گردیم سر خانه‌ی اول. فیلد را `private` نگه دارید و اگر زیرکلاس به کاری نیاز دارد، برای آن کار متد بگذارید.
:::

سطح دسترسی `protected` بین `private` و `public` است. عضو `protected` را کلاس‌های همان پکیج و زیرکلاس‌ها، حتی در پکیج‌های دیگر، می‌بینند. جای درستش معمولاً متدهایی است که **برای زیرکلاس‌ها** نوشته شده‌اند.

## override

### مفهوم چیست؟

همه‌ی هیولاها صدا دارند، ولی صدای زامبی با اسکلت فرق دارد. زیرکلاس می‌تواند متدی را که به ارث برده دوباره بنویسد تا رفتار خودش را داشته باشد. به این کار **بازنویسی** یا override می‌گویند.

### در جاوا چطور پیاده می‌شود؟

متدی با همان نام و همان پارامترها در زیرکلاس بنویسید و بالای آن `@Override` بگذارید:

<<< @/../code/src/main/java/ch07/dispatch/DispatchDemo.java

```text
Uuurgh!
Clack clack
...
The door is gone.
```

خود `@Override` چیزی را عوض نمی‌کند. با آن به کامپایلر می‌گویید «قصدم بازنویسی است، اگر نشد خبرم کن». فرض کنید موقع نوشتن کلاس شبح، `sound` را اشتباهی `soond` تایپ کرده‌اید:

![خط قرمز زیر Override در IntelliJ چون متد soond در ابرکلاس وجود ندارد](./images/07/override-typo.png)

```text
java: method does not override or implement a method from a supertype
```

بدون `@Override` این کد بی‌صدا کامپایل می‌شد، شبح هیچ‌وقت نمی‌گفت Booo و شما یک ساعت دنبال باگ می‌گشتید. همیشه آن را بنویسید.

لازم نیست امضای متد را از حفظ باشید. داخل کلاس `Ctrl+O` بزنید تا IntelliJ همه‌ی متدهای قابل بازنویسی را نشان دهد:

![پنجره‌ی Override Methods در IntelliJ برای کلاس Skeleton](./images/07/override-methods.png)

این پنجره مال کلاس `Skeleton` بازی نهایی است. پایین فهرست، متدهایی از `java.lang.Object` هم هست. آن‌ها را هم به ارث برده‌اید و [بعداً](#متدهای-کلاس-object) سراغشان می‌رویم.

### قاعده‌های بازنویسی

| قاعده | اگر رعایت نشود |
| --- | --- |
| نام و پارامترها یکی باشد | بازنویسی نیست، متد تازه‌ای است (overload) |
| نوع برگشتی همان باشد یا زیرنوع آن | خطای کامپایل |
| سطح دسترسی تنگ‌تر نشود | خطای کامپایل |
| متد ابرکلاس `final` نباشد | خطای کامپایل |

قاعده‌ی سوم از بقیه بیشتر دردسر درست می‌کند. اگر متد والد `public` باشد و شما `public` را فراموش کنید:

```text
error: sound() in Zombie cannot override sound() in Mob
    String sound() {
           ^
  attempting to assign weaker access privileges; was public
```

منطقش این است: هر کس یک `Mob` در دست دارد، طبق قول والد حق دارد `sound` را صدا بزند. فرزند نمی‌تواند این قول را پس بگیرد.

### override یا overload؟

این دو نام شبیه‌اند و در مصاحبه‌ها زیاد می‌پرسند:

| | override | overload |
| --- | --- | --- |
| کجا | در زیرکلاس | معمولاً در همان کلاس |
| پارامترها | همان | متفاوت |
| چه کسی انتخاب می‌کند | JVM هنگام اجرا، از روی شیء واقعی | کامپایلر، از روی نوع متغیرها |

## چندریختی

### مفهوم چیست؟

به این خط از مثال قبل برگردید:

```java
Mob[] mobs = {new Zombie(), new Skeleton(), new Mob()};
```

آرایه از نوع `Mob` است، ولی داخلش زامبی و اسکلت هم هست. چون هر زامبی یک هیولاست، هر جا `Mob` لازم باشد می‌شود زامبی گذاشت. بعد در حلقه فقط گفتیم `mob.sound()` و هر شیء صدای خودش را داد.

یک دستور و چند رفتار، بسته به شیئی که واقعاً آن‌جاست: این **چندریختی** (polymorphism) است.

برای فهمیدنش باید دو نوع را از هم جدا کنید:

- **نوع اعلام‌شده** (declared type): نوعی که برای متغیر نوشته‌اید. در این‌جا `Mob`.
- **نوع واقعی** (runtime type): کلاسی که شیء با `new` از آن ساخته شده. در این‌جا یک بار `Zombie` و یک بار `Skeleton`.

```mermaid
flowchart TD
  A["mob.sound()"] --> B["کامپایلر: نوع اعلام‌شده<br/>متد sound دارد؟"]
  B -- نه --> C["خطای کامپایل"]
  B -- بله --> D["هنگام اجرا:<br/>شیء واقعی از چه کلاسی است؟"]
  D -- Zombie --> E["Zombie.sound"]
  D -- Skeleton --> F["Skeleton.sound"]
```

کامپایلر با نوع اعلام‌شده تصمیم می‌گیرد **چه متدی را حق دارید صدا بزنید**. JVM هنگام اجرا با نوع واقعی تصمیم می‌گیرد **کدام نسخه اجرا شود**. به مرحله‌ی دوم ارسال پویا (dynamic dispatch) می‌گویند.

### با چشم خودتان ببینید

روی خط `System.out.println(mob.sound());` در `DispatchDemo` یک breakpoint بگذارید و تا دور دوم حلقه جلو بروید:

![دیباگر IntelliJ نشان می‌دهد متغیر mob از نوع Mob به شیئی از کلاس Skeleton اشاره می‌کند](./images/07/debugger.png)

در کد نوشته `Mob mob`، ولی دیباگر می‌گوید `mob = {Skeleton@1166}`. عدد بعد از `@` شماره‌ای است که دیباگر به شیء داده و برای شما فرق می‌کند. بقیه‌ی ابزارهای IntelliJ برای وراثت در [](skill:I4) آمده است.

### خب که چه؟

فایده‌اش وقتی معلوم می‌شود که هیولای تازه اضافه کنید. بدون چندریختی، حلقه‌ی بازی این شکلی می‌شد:

```java
if (type == 1) {
    zombieSound();
} else if (type == 2) {
    skeletonSound();
}
```

با هر هیولای تازه باید همه‌ی این `if`ها را در همه‌جای برنامه پیدا و اصلاح می‌کردید. با چندریختی، کلاس `Ghost` را می‌نویسید، یک `new Ghost()` در آرایه می‌گذارید و حلقه همان که بود می‌ماند.

### وقتی نوع دقیق لازم است

فقط زامبی در می‌شکند. با متغیری از نوع `Mob` نمی‌شود `breakDoor` را صدا زد، چون کامپایلر فقط نوع اعلام‌شده را می‌بیند. با `instanceof` می‌پرسیم و اگر جواب مثبت بود، متغیر تازه‌ای از نوع دقیق می‌گیریم:

```java
if (mob instanceof Zombie zombie) {
    zombie.breakDoor();
}
```

اگر دیدید کدتان پر از `instanceof` شده، احتمالاً رفتاری هست که باید متد بازنویسی‌شده باشد.

::: danger
ارسال پویا فقط برای متدهای معمولی شیء است. فیلدها و متدهای `static` از روی نوع **اعلام‌شده** انتخاب می‌شوند:

<<< @/../code/src/main/java/ch07/dispatch/HidingDemo.java

```text
derived method
base field
base static
```

در زیرکلاس فیلدی هم‌نام فیلد والد نسازید و متد `static` را با نام کلاس صدا بزنید، نه با شیء.
:::

## super

### مفهوم چیست؟

بازنویسی همیشه به معنی دور انداختن کار والد نیست. بیشتر وقت‌ها می‌خواهید **همان کار انجام شود و چیزی هم به آن اضافه شود**. با `super` از داخل زیرکلاس به نسخه‌ی والد دسترسی دارید.

### super واقعاً کجا به کار می‌آید؟

بازی ماینکرفت در هر لحظه متد `tick` همه‌ی موجودات را صدا می‌زند. طبق [مستندات NeoForge](https://docs.neoforged.net/docs/entities/)، ابزاری که با آن برای این بازی مود می‌سازند، این کارهای مشترک در `baseTick` انجام می‌شود که `tick` کلاس `Entity` آن را صدا می‌زند: آتش گرفتن، یخ زدن، شنا کردن و رد شدن از پورتال. موجودات زنده غرق شدن را هم به آن اضافه می‌کنند.

حالا شما کریپر را می‌نویسید و می‌خواهید در هر `tick` فتیله‌اش را هم جلو ببرید. پس `tick` را بازنویسی می‌کنید. اگر داخلش `super.tick()` را صدا نزنید، زنجیره همان‌جا قطع می‌شود و کریپر شما موجودی است که منفجر می‌شود ولی نه آتش می‌گیرد و نه غرق می‌شود. یک خط `super.tick()` همه‌ی آن رفتارها را نگه می‌دارد.

در اندروید این موضوع آن‌قدر مهم است که اگر فراموشش کنید، برنامه خطا می‌دهد. مستندات متد [`onCreate`](https://developer.android.com/reference/android/app/Activity#onCreate(android.os.Bundle)) که با باز شدن هر صفحه‌ی برنامه اجرا می‌شود، می‌گوید:

<blockquote dir="ltr" lang="en">

Derived classes must call through to the super class's implementation of this method. If they do not, an exception will be thrown.

</blockquote>

یعنی زیرکلاس باید نسخه‌ی ابرکلاس را صدا بزند، وگرنه استثنا پرتاب می‌شود.

### در جاوا چطور پیاده می‌شود؟

`super` دو شکل دارد.

**شکل اول، `super.method()`:** نسخه‌ی والدِ یک متد را صدا می‌زند. زامبی زره‌پوش همان زامبی است، با این فرق که زره اول بخشی از ضربه را می‌گیرد و باقی‌مانده به بدن می‌رسد:

<<< @/../code/src/main/java/ch07/parent/SuperDemo.java

```text
Hit 1: plain=14 armored=20
Hit 2: plain=8 armored=16
Hit 3: plain=2 armored=10
```

`ArmoredZombie` نمی‌داند جان چطور کم می‌شود و لازم هم نیست بداند. فقط سهم زره را حساب می‌کند و بقیه را به والد می‌سپارد.

::: danger
اگر به‌جای `super.takeDamage(...)` بنویسید `takeDamage(...)`، متد خودش را صدا می‌زند و این کار تمام نمی‌شود تا `StackOverflowError` بگیرید.
:::

**شکل دوم، `super(...)`:** سازنده‌ی والد را صدا می‌زند. هر زامبی اول باید یک هیولای سالم باشد، پس سازنده‌ها از بالای زنجیره به پایین اجرا می‌شوند:

<<< @/../code/src/main/java/ch07/parent/ConstructorOrder.java

```text
1. Entity is ready
2. Monster is ready
3. Boss is ready
```

در این کد `super()` ننوشتیم. اگر خودتان ننویسید، کامپایلر `super()` بدون پارامتر را در شروع سازنده می‌گذارد. وقتی والد سازنده‌ی بدون پارامتر ندارد، همین کار خودکار خطایی می‌دهد که بار اول گیج‌کننده است:

```text
error: constructor Mob in class Mob cannot be applied to given types;
class Zombie extends Mob {
^
  required: String
  found:    no arguments
```

راه‌حل: سازنده‌ای برای `Zombie` بنویسید که `super("Zombie")` را صدا بزند.

### تغییر تازه‌ی جاوا ۲۵

نزدیک سی سال قانون این بود: `super(...)` باید **اولین** دستور سازنده باشد. در جاوا ۲۵ این قانون با [JEP 513](https://openjdk.org/jeps/513) شل‌تر شد. دلیلش را با یک باگ واقعی ببینید:

<<< @/../code/src/main/java/ch07/parent/ConstructorTrap.java

```text
Hello, null
Hello, Sara
```

`LateGreeter` نام Sara را گرفته ولی به null سلام کرده است! ترتیب را دنبال کنید: سازنده‌ی والد زودتر اجرا می‌شود، متد `name()` را صدا می‌زند، نسخه‌ی بازنویسی‌شده‌ی فرزند اجرا می‌شود، ولی فیلد `name` فرزند هنوز مقدار نگرفته است.

`EarlyGreeter` با قانون تازه نوشته شده. فیلد را قبل از `super()` پر می‌کند و مشکل حل می‌شود. این کد در جاوا ۲۴ و قبل‌تر به‌طور عادی کامپایل نمی‌شود.

متن JEP به توصیه‌ی کتاب Effective Java هم اشاره می‌کند: سازنده نباید متد قابل بازنویسی را صدا بزند. امکان تازه این توصیه را باطل نمی‌کند. اگر نویسنده‌ی والد این توصیه را رعایت کرده بود، باگی هم نبود.

## کلاس انتزاعی

### مفهوم چیست؟

`new Mob()` یعنی چه؟ هیولایی که نه زامبی است و نه اسکلت، فقط «هیولا». در بازی چنین چیزی نداریم. در مثال قبل برای صدایش مجبور شدیم `"..."` بنویسیم که معنی خاصی ندارد.

**کلاس انتزاعی** (abstract class) کلاسی است که عمداً ناقص مانده است. بخش مشترک را دارد و جاهای خالی را مشخص می‌کند، ولی از خودش نمی‌شود شیء ساخت. **متد انتزاعی** همان جای خالی است: نام و پارامتر دارد و بدنه ندارد. هر زیرکلاس معمولی باید پرش کند.

### در جاوا چطور پیاده می‌شود؟

این کلاس `Mob` بازی نهایی ماست:

<<< @/../code/src/main/java/ch07/game/Mob.java

سه جور متد در آن هست و هر کدام پیامی برای نویسنده‌ی زیرکلاس دارد:

| متد | پیام |
| --- | --- |
| `protected abstract String sound()` | باید بنویسی |
| `protected void attack(...)` | اگر خواستی عوض کن |
| `public final void takeTurn(...)` | حق نداری عوض کنی |

`takeTurn` ترتیب یک نوبت را مشخص می‌کند: مرده‌ها بازی نمی‌کنند، بعد صدا، بعد حمله. ترتیب در والد قفل شده و جزئیات به عهده‌ی فرزند است. این ترفند اولین **الگوی طراحی** شماست، یعنی راه‌حلی که آن‌قدر تکرار شده که اسم گرفته: [](skill:P1). در فصل‌های بعد الگوهای دیگری هم می‌بینید.

به تصویر پنجره‌ی Override Methods برگردید. `takeTurn` در فهرست نیست، چون `final` است. `final` روی کلاس هم کار می‌کند: از `final class` نمی‌شود ارث برد. کلاس `String` جاوا `final` است.

اگر زیرکلاس جای خالی را پر نکند یا کسی `new Mob(...)` بنویسد، کامپایلر جلویش را می‌گیرد:

```text
error: Zombie is not abstract and does not override abstract method sound() in Mob
error: Mob is abstract; cannot be instantiated
```

زیرکلاس‌ها حالا فقط تفاوت‌ها را دارند. زامبی با حمله‌ی پیش‌فرض کنار آمده است:

<<< @/../code/src/main/java/ch07/game/Zombie.java

اسکلت تا وقتی تیر دارد شلیک می‌کند:

<<< @/../code/src/main/java/ch07/game/Skeleton.java

به `super.attack(target)` دقت کنید. اسکلت شرط خودش را اضافه کرده و خود ضربه زدن را به والد سپرده است.

## متدهای کلاس Object

### مفهوم چیست؟

گفتیم همه‌ی کلاس‌ها به `Object` می‌رسند. پس هر شیئی که در عمرتان بسازید چند متد آماده دارد. سه‌تای آن‌ها را مدام بازنویسی می‌کنید:

| متد | سؤالی که جواب می‌دهد | پیش‌فرض `Object` |
| --- | --- | --- |
| `toString()` | تو را چطور چاپ کنم؟ | نام کلاس، `@` و یک عدد مبنای ۱۶ |
| `equals(Object)` | با این یکی برابری؟ | فقط اگر همان شیء باشد |
| `hashCode()` | خلاصه‌ی عددی تو چیست؟ | عددی که به محتوا ربط ندارد |

### در جاوا چطور پیاده می‌شود؟

بازیکن صندوقی را در خانه‌ی (۳، ۷) نقشه باز کرده است. بعداً دوباره به (۳، ۷) می‌رسد. باید بفهمیم این همان جاست:

<<< @/../code/src/main/java/ch07/identity/IdentityDemo.java

```text
false
true
(3, 7)
true
```

`RawPosition` چیزی را بازنویسی نکرده، پس دو شیء جدا با مختصات یکسان از نظر `equals` برابر نیستند. `BlockPosition` محتوا را مقایسه می‌کند:

<<< @/../code/src/main/java/ch07/identity/BlockPosition.java

مستندات جاوا برای `equals` [قرارداد](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Object.html#equals(java.lang.Object)) گذاشته است. اگر `a` با `b` برابر است، `b` هم باید با `a` برابر باشد. اگر `a` با `b` و `b` با `c` برابر است، `a` و `c` هم برابرند. هیچ شیئی با `null` برابر نیست.

خط آخر خروجی را ببینید: `opened.contains(...)` شیء تازه‌ای گرفت و باز هم `true` داد، چون `ArrayList` برای پیدا کردن از `equals` شما استفاده می‌کند. با `RawPosition` جواب `false` بود و صندوق دوباره باز می‌شد.

یک قرارداد دیگر هم هست: **اشیای برابر باید `hashCode` برابر داشته باشند**. پس این دو متد را همیشه با هم بنویسید. دلیلش وقتی روشن می‌شود که در [فصل ۱۰](./10-generics-collections) به `HashMap` برسید.

::: danger
امضای درست `equals(Object other)` است. اگر بنویسید `equals(BlockPosition other)`، متد تازه‌ای ساخته‌اید و `contains` از آن خبر ندارد. `@Override` این اشتباه را هم می‌گیرد.
:::

::: tip
اگر کلاس فقط نگه‌دارنده‌ی داده است، `record` بهتر است، چون هر سه متد را خودش دارد: `record BlockPosition(int x, int y) {}`.
:::

## دعوای قدیمی: وراثت خوب است یا بد؟ {#inheritance-debate}

تا این‌جا همه‌چیز خوب بود. حالا بشنوید که بزرگان این رشته بیش از نیم قرن است سر همین موضوع بحث دارند.

**آلن کی** عبارت «شی‌گرا» را ساخت. در سال ۲۰۰۳ کسی با ایمیل از او پرسید منظورش از این عبارت چه بوده. کی وراثت را در فهرستش نیاورد و درباره‌ی روزهای اول [نوشت](https://www.purl.org/stefan_ram/pub/doc_kay_oop_en):

<blockquote dir="ltr" lang="en">

I didn't like the way Simula I or Simula 67 did inheritance [...] So I decided to leave out inheritance as a built-in feature until I understood it better.

</blockquote>

یعنی از شکل وراثت در زبان Simula خوشش نمی‌آمد و تصمیم گرفت آن را کنار بگذارد تا بهتر بفهمدش.

**جیمز گاسلینگ** جاوا را ساخت. آلن هولوب در [مقاله‌ای با عنوان تند «extends شر است»](https://www.infoworld.com/article/2160788/why-extends-is-evil.html) تعریف می‌کند که در جلسه‌ای از گاسلینگ پرسیدند اگر جاوا را از نو بسازی چه چیزی را عوض می‌کنی. جواب داد: «کلاس‌ها را کنار می‌گذاشتم.» خنده‌ها که خوابید، توضیح داد مشکل خود کلاس نیست و مشکل `extends` است. این روایت را فقط از زبان هولوب داریم و متن ضبط‌شده‌ای از جلسه پیدا نکردیم.

**باربارا لیسکوف** که بعدها جایزه‌ی تورینگ گرفت، در سال ۱۹۸۷ سؤال بهتری پرسید: کی حق داریم چیزی را زیرنوع چیز دیگری بدانیم؟ این جواب اوست:

![بخشی از مقاله‌ی لیسکوف درباره‌ی خاصیت جایگزینی](./images/07/liskov-1987.png)

<small>تصویر از: Barbara Liskov، Data Abstraction and Hierarchy، ضمیمه‌ی مجموعه‌مقالات OOPSLA '87، صفحه‌ی ۲۵.</small>

به زبان ساده: اگر برنامه‌ای با `Mob` درست کار می‌کند، باید بشود هر زیرنوع `Mob` را جای آن گذاشت و برنامه همچنان درست کار کند. امروز به این **اصل جایگزینی لیسکوف** می‌گویند.

### وقتی قول والد شکسته می‌شود

یک روستایی صلح‌طلب به بازی اضافه می‌کنیم. جان دارد، صدا دارد، پس `extends Mob`. ولی نمی‌جنگد، پس در `attack` با `throw` برنامه را با یک خطا متوقف می‌کنیم (شرح `throw` در [فصل ۹](./09-exceptions) می‌آید):

<<< @/../code/src/main/java/ch07/debate/VillagerTrap.java

```text
Zombie: Uuurgh!
Villager: Hmm.
Exception in thread "main" java.lang.UnsupportedOperationException: villagers do not fight
```

کد کامپایل شد و وسط بازی از کار افتاد. «روستایی یک هیولاست» در فارسی هم جمله‌ی عجیبی بود. حلقه‌ی بازی به قول `Mob` اعتماد کرده بود و `Villager` این قول را شکست.

خود جاوا هم از این اشتباه‌ها دارد. کلاس `Stack` از `Vector` ارث برده است. پشته یعنی فقط از بالا بردار و بگذار، ولی `Vector` اجازه می‌دهد به هر جایی دست بزنید و `Stack` این متدها را هم به ارث برده:

<<< @/../code/src/main/java/ch07/debate/StackSurprise.java

```text
[middle, sneaked in, top]
top
```

از ته ستون بشقاب برداشتیم و یکی هم وسطش چپاندیم. [مستندات Stack](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Stack.html) امروز پیشنهاد می‌کند به‌جای آن از `Deque` استفاده کنید. کلاس `Stack` از نسخه‌ی ۱٫۰ مانده است و نمی‌شود پاکش کرد، چون برنامه‌های قدیمی از کار می‌افتند.

### در عمل چه خبر است؟

سه پژوهشگر به‌جای بحث سراغ آمار رفتند و در سال ۲۰۱۳ نتیجه‌ی بررسی [کد ۹۳ پروژه‌ی متن‌باز جاوا](https://doi.org/10.1007/978-3-642-39038-8_24) را با بیش از ۲۰۰ هزار کلاس و اینترفیس منتشر کردند. حدود دو سوم رابطه‌های وراثت واقعاً برای زیرنوع بودن لازم بود، یعنی همان کاری که ما با `Mob[]` کردیم. در حدود ۲۲ درصد دیگر فقط کد والد دوباره استفاده شده بود و می‌شد راه دیگری رفت. نتیجه گرفتند که دست‌کم در این پروژه‌ها جای نگرانی از سوءاستفاده نیست.

ماینکرفت هم بی‌عیب نیست. مستندات NeoForge درباره‌ی درخت `Mob` [می‌نویسد](https://docs.neoforged.net/docs/entities/livingentity) که «خیلی به‌هم‌ریخته» است و می‌پرسد چرا زنبور و طوطی جزو موجودات پرنده نیستند. وقتی هر کلاس فقط یک والد دارد، دیر یا زود به چنین جایی می‌رسید.

### به نظر من

با گاسلینگ تا آخر راه نمی‌روم. وراثت ابزار خوبی است و در همین فصل کد تکراری را جمع کرد. دردسر وقتی شروع می‌شود که برای صرفه‌جویی در چند خط کد سراغش برویم. من قبل از نوشتن `extends` سه سؤال می‌پرسم:

1. جمله‌ی «هر X یک Y است» درست است؟
2. **همه‌ی** متدهای والد برای فرزند معنی دارند؟ روستایی این‌جا رد می‌شود.
3. والد برای ارث‌بری طراحی شده، یا من دارم از کلاسی ارث می‌برم که نویسنده‌اش فکرش را هم نکرده؟

اگر جواب یکی «نه» بود، راه بهتر معمولاً این است که شیء دیگر را در یک فیلد نگه دارید. به این کار ترکیب می‌گویند و موضوع [فصل ۸](./08-interfaces-composition) است.

## کارگاه: شب اول

### گام ۱: نقشه

```mermaid
classDiagram
  class Mob {
    <<abstract>>
    -String name
    -int health
    -int power
    +takeTurn(Player target) void
    #sound()* String
    #attack(Player target) void
    +takeDamage(int amount) void
  }
  class Zombie {
    #sound() String
  }
  class ArmoredZombie {
    -int armor
    +takeDamage(int amount) void
  }
  class Skeleton {
    -int arrows
    #sound() String
    #attack(Player target) void
  }
  class Bomber {
    -int fuse
    #sound() String
    #attack(Player target) void
  }
  Mob <|-- Zombie
  Mob <|-- Skeleton
  Mob <|-- Bomber
  Zombie <|-- ArmoredZombie
  Mob ..> Player
```

### گام ۲: نسخه‌ی اول

::: tip کار شما
یک پروژه‌ی Maven تازه به نام `first-night` بسازید، `Mob`، `Zombie` و `Skeleton` را از بخش‌های قبل و دو کلاس زیر را در آن بگذارید و اولین commit را بزنید. بلد نیستید؟ [](skill:M1) و [](skill:G1) را بخوانید و برگردید.
:::

<<< @/../code/src/main/java/ch07/game/Player.java

<<< @/../code/src/main/java/ch07/game/FirstNight.java

`Bomber` و `ArmoredZombie` هنوز وجود ندارند، پس خط ۶ را فعلاً این‌طور بنویسید:

```java
Mob[] mobs = {new Zombie(), new Skeleton(2)};
```

پیام commit: `Add first night with zombie and skeleton`.

### گام ۳: دو هیولا، دو شاخه، یک تداخل

فرض کنید دو نفرید و هر کس یک هیولا می‌سازد. هر دو نقش را خودتان بازی کنید.

**نفر اول** از `main` شاخه‌ی `bomber` را می‌سازد. `Bomber` دو نوبت هیس می‌کند و در نوبت سوم منفجر می‌شود:

<<< @/../code/src/main/java/ch07/game/Bomber.java

`new Bomber()` را به آرایه‌ی `FirstNight` اضافه می‌کند و commit می‌زند.

**نفر دوم** به `main` برمی‌گردد و شاخه‌ی `armored-zombie` را می‌سازد. او هنوز از `Bomber` خبر ندارد:

<<< @/../code/src/main/java/ch07/game/ArmoredZombie.java

او هم `new ArmoredZombie(8)` را به **همان خط** آرایه اضافه می‌کند و commit می‌زند. حالا هر دو شاخه به `main` می‌آیند:

```text
$ git switch main
$ git merge bomber
Fast-forward
$ git merge armored-zombie
Auto-merging src/main/java/ch07/game/FirstNight.java
CONFLICT (content): Merge conflict in src/main/java/ch07/game/FirstNight.java
Automatic merge failed; fix conflicts and then commit the result.
```

گیت دو نسخه از یک خط دارد و نمی‌داند کدام را می‌خواهید. `FirstNight.java` را باز کنید:

```text
<<<<<<< HEAD
        Mob[] mobs = {new Zombie(), new Skeleton(2), new Bomber()};
=======
        Mob[] mobs = {new Zombie(), new Skeleton(2), new ArmoredZombie(8)};
>>>>>>> armored-zombie
```

بالای `=======` نسخه‌ی `main` است و پایینش نسخه‌ی شاخه‌ای که دارد می‌آید. ما هر دو هیولا را می‌خواهیم. این پنج خط را با یک خط عوض کنید:

```java
Mob[] mobs = {new Zombie(), new Skeleton(2), new Bomber(), new ArmoredZombie(8)};
```

برنامه را اجرا کنید و وقتی درست بود، `git add .` و `git commit` بزنید تا merge تمام شود. تاریخچه این شکلی است:

```text
*   6929115 Merge armored zombie
|\
| * 73283f9 Add armored zombie
* | f62d441 Add bomber
|/
* fbf552a Add first night with zombie and skeleton
```

این کار را در پروژه‌ی تیمی هفته‌ای چند بار انجام می‌دهید. شرح کامل: [](skill:G6).

به یک چیز دیگر هم دقت کنید. دو نفر دو هیولا ساختند و **هیچ‌کدام** به `Mob` یا حلقه‌ی بازی دست نزد. تنها برخوردشان یک خط آرایه بود. این همان فایده‌ی چندریختی است.

### گام ۴: شب چطور گذشت؟

```text
--- Turn 1 ---
Zombie: Uuurgh!
Skeleton: Twang!
Bomber: Tssss...
Armored zombie: Uuurgh!
Sara: 30 hp
--- Turn 2 ---
Zombie: Uuurgh!
Skeleton: Twang!
Bomber: Tssss...
Armored zombie: Uuurgh!
Sara: 20 hp
--- Turn 3 ---
Zombie: Uuurgh!
Skeleton: Clack clack
Armored zombie: Uuurgh!
Sara: 14 hp
--- Turn 4 ---
Zombie: Uuurgh!
Armored zombie: Uuurgh!
Sara: 8 hp
--- Morning ---
Zombie (0 hp)
Skeleton (0 hp)
Bomber (0 hp)
Armored zombie (8 hp)
```

سارا با ۸ جان به صبح رسید. `Bomber` کجاست؟ ۱۰ جان داشت و هر نوبت ۵ تا از دست داد، پس قبل از انفجار مرد. عدد ۵ را در `mob.takeDamage(5)` به ۳ تغییر دهید و ببینید شب چطور تمام می‌شود.

روی نام `Mob` بروید و `Ctrl+H` بزنید تا درخت کامل را ببینید:

![درخت وراثت کلاس Mob در پنجره‌ی Hierarchy](./images/07/type-hierarchy.png)

`Villager` این تصویر از مثال بخش قبل مانده است و در پروژه‌ی شما نیست.

### گام ۵: قول‌های بازی

هر تست این فایل یک قول بازی را بررسی می‌کند:

<<< @/../code/src/test/java/ch07/game/MobTest.java

چیز تازه‌اش `@BeforeEach` است. JUnit متد `startNewNight` را **پیش از هر تست** از نو اجرا می‌کند، پس هر تست با سارای ۴۰ جانی شروع می‌شود و ضربه‌های تست قبلی اثری روی آن ندارد.

::: tip آزمایش
در `Mob.takeDamage` عبارت `Math.max(0, health - amount)` را به `health - amount` تغییر دهید. `healthNeverDropsBelowZero` قرمز می‌شود. باگِ شروع فصل برگشت، ولی این بار چند ثانیه بعد از نوشتنش پیدا شد. تغییر را برگردانید و همه‌چیز را commit کنید.
:::

## خلاصه

| مفهوم | در یک جمله | در جاوا |
| --- | --- | --- |
| وراثت | فرزند همه‌ی رفتار والد را دارد و چیزی اضافه می‌کند | `extends` |
| بازنویسی | فرزند نسخه‌ی خودش از یک متد را می‌نویسد | `@Override` |
| چندریختی | یک فراخوانی، رفتار بر اساس شیء واقعی | `Mob m = new Zombie()` |
| `super.method()` | کار والد انجام شود، من هم چیزی اضافه کنم | `super.attack(target)` |
| `super(...)` | اول والد ساخته شود | در سازنده |
| کلاس انتزاعی | بخش مشترک به‌علاوه‌ی جای خالی | `abstract` |
| قفل کردن | کسی عوضش نکند | `final` |
| برابری | دو شیء با محتوای یکسان برابرند | `equals` همراه `hashCode` |

سه چیز را یادتان بماند:

- کامپایلر به نوع متغیر نگاه می‌کند و JVM به شیء واقعی.
- همیشه `@Override` بنویسید و `equals` را بدون `hashCode` رها نکنید.
- قبل از `extends` بپرسید همه‌ی قول‌های والد برای فرزند درست است یا نه.

## تمرین‌ها

پاسخ همه‌ی تمرین‌های این بخش همین‌جاست. اول خودتان بنویسید، بعد بازشان کنید. سطح هر تمرین با ★ مشخص شده است. برای هر تمرین برنامه‌نویسی یک شاخه بسازید و وقتی تست‌ها سبز شد، آن را به `main` بیاورید.

### الف) خروجی را حدس بزنید

اول روی کاغذ بنویسید، بعد اجرا کنید.

**۱. (★)** خروجی این برنامه چیست؟

<<< @/../code/src/main/java/ch07/quiz/SelfCallQuiz.java

::: details پاسخ
```text
[Night Report]
```

`print` در والد نوشته شده، ولی `title()` داخل آن هم از روی شیء واقعی انتخاب می‌شود. نسخه‌ی فرزند اجرا می‌شود و با `super.title()` کلمه‌ی Report را از والد می‌گیرد. `takeTurn` بازی ما هم همین‌طور کار می‌کند.
:::

**۲. (★★)** خروجی این یکی چطور؟

<<< @/../code/src/main/java/ch07/quiz/OverloadQuiz.java

::: details پاسخ
```text
mob meets mob
zombie meets zombie
mob meets mob
```

پارامتر دو متد فرق دارد، پس این overload است و بازنویسی نیست. کامپایلر از روی نوع **اعلام‌شده** انتخاب می‌کند. `first` از نوع `Mob` است و `Mob` فقط یک `meet` دارد. در خط آخر هم آرگومان از نوع `Mob` اعلام شده و فقط به `meet(Mob)` می‌خورد.
:::

### ب) چرا کامپایل نمی‌شود؟

**۳. (★)** خطا را پیدا و درست کنید:

```java
class Mob {
    private final String name;

    Mob(String name) {
        this.name = name;
    }
}

class Zombie extends Mob {
}
```

::: details پاسخ
`Zombie` سازنده ندارد، پس کامپایلر سازنده‌ای می‌سازد که `super()` بدون پارامتر را صدا می‌زند و `Mob` چنین سازنده‌ای ندارد. این سازنده را به `Zombie` اضافه کنید:

```java
Zombie() {
    super("Zombie");
}
```
:::

**۴. (★)** این یکی:

```java
class Mob {
    final void takeTurn() {
    }
}

class Zombie extends Mob {
    void takeTurn() {
    }
}
```

::: details پاسخ
```text
error: takeTurn() in Zombie cannot override takeTurn() in Mob
  overridden method is final
```

نویسنده‌ی `Mob` با `final` گفته ترتیب نوبت را کسی عوض نکند. راه درست حذف `final` نیست. رفتار زامبی را در متدی مثل `attack` بنویسید که برای بازنویسی گذاشته شده است.
:::

### پ) کد بنویسید تا تست سبز شود

**۵. (★)** اسکلت سپردار دو ضربه‌ی اول را کاملاً دفع می‌کند و بعد مثل بقیه ضربه می‌خورد. این کد باگ دارد:

```java
@Override
public void takeDamage(int amount) {
    if (shield > 0) {
        shield--;
    }
}
```

اول **تستی بنویسید** که باگ را نشان دهد و قرمز شود. بعد کد را درست کنید.

::: details پاسخ
بعد از شکستن سپر، اسکلت دیگر هیچ‌وقت آسیب نمی‌بیند، چون کسی `super.takeDamage` را صدا نمی‌زند. این تست آن را می‌گیرد:

<<< @/../code/src/test/java/ch07/practice/ShieldedSkeletonTest.java

```text
ShieldedSkeletonTest.thirdHitReachesTheBody:28 expected: <10> but was: <15>
```

<<< @/../code/src/main/java/ch07/practice/ShieldedSkeleton.java
:::

از این‌جا به بعد تست را ما می‌دهیم و کد را شما می‌نویسید. تست قرمز است، چون کلاس هنوز نیست. کلاس و متدهای خالی بسازید تا کامپایل شود و بعد تست‌ها را یکی‌یکی سبز کنید. روش کار با مثال در [](skill:T3) است.

![یک تست شکست‌خورده و دو تست موفق در IntelliJ](./images/07/test-red.png)

![هر سه تست موفق در IntelliJ](./images/07/test-green.png)

**۶. (★★)** صورت این تمرین فقط تست آن است. بخوانید، بفهمید تک‌تیرانداز چه کار می‌کند و کلاس `Sniper` را بنویسید.

<<< @/../code/src/test/java/ch07/practice/SniperTest.java

::: details راهنمایی
`Sniper` از `Skeleton` ارث می‌برد و قدرت هر تیر ۴ است. چه شمارنده‌ای لازم دارید؟ اگر تیر تمام شده باشد چه کسی جلوی شلیک را می‌گیرد؟
:::

::: details پاسخ
<<< @/../code/src/main/java/ch07/practice/Sniper.java

در هر نوبت سوم دو بار شلیک می‌کند. لازم نبود شرط تمام شدن تیر را دوباره بنویسیم، چون `super.attack` آن را دارد.
:::

**۷. (★★)** کلاس `Item` را برای وسایل کوله‌پشتی بنویسید. دو وسیله با نام و سطح یکسان برابرند.

<<< @/../code/src/test/java/ch07/practice/ItemTest.java

::: details پاسخ
<<< @/../code/src/main/java/ch07/practice/Item.java

نام را با `equals` مقایسه کردیم، نه با `==`. دو رشته‌ی هم‌متن ممکن است دو شیء جدا باشند.
:::

**۸. (★★★)** در بازی ما `Player` و `Mob` هر دو `name`، `health`، `takeDamage` و `isAlive` دارند. کد تکراری‌ای که شروع فصل از آن فرار کردیم برگشته است! کلاس‌های `Player`، `Mob` و `Zombie` را در پکیج `ch07.practice` کپی کنید تا بازی اصلی دست نخورد. بعد ابرکلاس `LivingEntity` را بیرون بکشید تا هیولا بتواند به **هر موجود زنده‌ای** حمله کند، حتی به هیولای دیگر.

<<< @/../code/src/test/java/ch07/practice/LivingThingsTest.java

::: details راهنمایی
IntelliJ بخشی از کار را انجام می‌دهد. روی نام کلاس `Player` راست‌کلیک کنید و از منوی Refactor گزینه‌ی Extract Superclass را بزنید. بعد نوع پارامتر `attack` را عوض کنید.
:::

::: details پاسخ
<<< @/../code/src/main/java/ch07/practice/LivingThings.java

به نمودار ماینکرفت در اول فصل برگردید. آن‌ها هم به همین کلاس رسیده‌اند، با همین نام.
:::

### ت) طراحی

**۹. (★★)** با سه سؤال بخش «به نظر من» بگویید کدام وراثت‌ها درست‌اند: `Car extends Engine`، `SavingsAccount extends BankAccount`، `Playlist extends ArrayList`، `Dog extends Animal`.

::: details پاسخ
- `Car extends Engine`: نه. ماشین موتور **دارد**. موتور باید فیلد باشد.
- `SavingsAccount extends BankAccount`: معمولاً بله. حساب پس‌انداز نوعی حساب است و هر کاری با حساب عادی می‌کنید باید با آن هم بشود. اگر پس‌انداز اجازه‌ی برداشت ندهد و والد چنین قولی داده باشد، جواب عوض می‌شود.
- `Playlist extends ArrayList`: نه. همان اشتباه `Stack` است. همه‌ی متدهای `ArrayList` به پلی‌لیست می‌رسد، حتی آن‌هایی که نمی‌خواهید.
- `Dog extends Animal`: بله، اگر متدهای `Animal` برای سگ معنی داشته باشند. «هر سگ یک حیوان است» شرط لازم است و به‌تنهایی کافی نیست.
:::

### ث) سؤال‌های مصاحبه

**۱۰.** بلند و بدون نگاه کردن به متن جواب بدهید، انگار جلوی مصاحبه‌کننده نشسته‌اید:

1. فرق override و overload چیست؟
2. چرا نمی‌شود متد `static` را بازنویسی کرد؟
3. اگر `equals` را بازنویسی کنیم و `hashCode` را نه، چه می‌شود؟
4. کلاس انتزاعی می‌تواند سازنده داشته باشد؟ به چه دردی می‌خورد؟
5. چرا صدا زدن متد قابل بازنویسی در سازنده خطرناک است؟

::: details پاسخ
1. override در زیرکلاس و با همان پارامترهاست و JVM هنگام اجرا از روی شیء واقعی انتخابش می‌کند. overload نام یکسان با پارامتر متفاوت است و کامپایلر از روی نوع اعلام‌شده انتخابش می‌کند.
2. متد `static` مال کلاس است و به شیء کاری ندارد. بازنویسی با نگاه کردن به شیء واقعی کار می‌کند. متد `static` هم‌نام در فرزند، متد والد را فقط پنهان می‌کند.
3. دو شیء برابر ممکن است `hashCode` متفاوت بگیرند. قرارداد جاوا شکسته است و کلاس‌هایی که به `hashCode` تکیه دارند شیء را پیدا نمی‌کنند. نمونه‌اش `HashMap` است که در [فصل ۱۰](./10-generics-collections) می‌آید.
4. بله. از کلاس انتزاعی مستقیم شیء نمی‌سازیم، ولی سازنده‌ی فرزند با `super(...)` آن را صدا می‌زند تا فیلدهای والد مقدار بگیرند. `Mob` همین کار را می‌کند.
5. نسخه‌ی فرزند اجرا می‌شود، در حالی که فیلدهای فرزند هنوز مقدار نگرفته‌اند. `Hello, null` را به یاد بیاورید.
:::

### ج) داوری آنلاین

| مسئله | سایت | چه چیزی را تمرین می‌کنید |
| --- | --- | --- |
| [Java Inheritance I](https://www.hackerrank.com/challenges/java-inheritance-1/problem) و [II](https://www.hackerrank.com/challenges/java-inheritance-2/problem) | HackerRank | `extends` |
| [Java Method Overriding](https://www.hackerrank.com/challenges/java-method-overriding/problem) | HackerRank | `@Override` |
| [Java Method Overriding 2](https://www.hackerrank.com/challenges/java-method-overriding-2-super-keyword/problem) | HackerRank | `super` |
| [Java Abstract Class](https://www.hackerrank.com/challenges/java-abstract-class/problem) | HackerRank | `abstract` |
| [Java Instanceof keyword](https://www.hackerrank.com/challenges/java-instanceof-keyword/problem) | HackerRank | `instanceof` |
| [Mutant Flatworld Explorers](https://onlinejudge.org/external/1/118.pdf) | UVa 118 | چالش: یک کلاس انتزاعی `Instruction` بسازید و هر دستور `L`، `R` و `F` را زیرکلاس آن کنید |

### تمرین تحویلی

تمرین ۳ درس، «حقوق کارکنان»، با همین فصل انجام می‌شود. شرحش در [صفحه‌ی تمرین‌ها](/course/exercises) است.

## یادداشت منابع

منابعی که در متن به آن‌ها استناد شده است:

- Barbara Liskov، [Data Abstraction and Hierarchy](https://john.cs.olemiss.edu/~hcc/csci555/notes/localcopy/Liskov_Data_Abstraction_and_Hierarchy_1987.pdf)، ضمیمه‌ی مجموعه‌مقالات OOPSLA '87، ۱۹۸۷، بخش ۳.۳
- Ewan Tempero، Hong Yul Yang، James Noble، [What Programmers do with Inheritance in Java](https://www.cs.auckland.ac.nz/~ewan/qualitas/studies/inheritance/TemperoYangNobleECOOP2013-pre.pdf)، ECOOP 2013، بخش ۷
- Alan Kay، [ایمیل به Stefan Ram](https://www.purl.org/stefan_ram/pub/doc_kay_oop_en)، ۲۳ ژوئیه‌ی ۲۰۰۳
- Allen Holub، [Why extends is evil](https://www.infoworld.com/article/2160788/why-extends-is-evil.html)، JavaWorld، ۱ اوت ۲۰۰۳
- Archie Cobbs، Gavin Bierman، [JEP 513: Flexible Constructor Bodies](https://openjdk.org/jeps/513)
- [Java Language Specification، ویرایش Java SE 25، فصل ۸](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html) (قاعده‌های بازنویسی)
- Javadoc جاوا ۲۵: [Object](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Object.html)، [Stack](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Stack.html)
- مستندات [NeoForge](https://docs.neoforged.net/docs/entities/) و [Android Activity](https://developer.android.com/reference/android/app/Activity)

برای مطالعه‌ی بیشتر:

- Core Java, Vol. I: Fundamentals، Cay S. Horstmann
- Introduction to Java Programming and Data Structures، Y. Daniel Liang
- Java How to Program: An Objects-Natural Approach، Paul Deitel، Harvey Deitel
- Effective Java، Joshua Bloch

---
status: draft
---

# Maven و CI

پروژه‌ی شما به کتابخانه‌ی JUnit نیاز دارد. از کجا دانلودش کنید؟ کدام نسخه؟ کجا بگذارید؟ هم‌تیمی‌تان هم باید همین کارها را تکرار کند؟

Maven برنامه‌ای است که این‌ها را از روی یک فایل انجام می‌دهد: کتابخانه‌ها را می‌گیرد، کد را کامپایل می‌کند، تست‌ها را اجرا می‌کند و خروجی می‌سازد. هر کس فایل را داشته باشد، پروژه را دقیقاً مثل شما می‌سازد.

## ساختار پروژه، `pom.xml`، `mvn test` {#m1}

در IntelliJ از `File > New > Project` یک پروژه‌ی جاوا بسازید و Build system را روی Maven و JDK را روی ۲۵ بگذارید. این پوشه‌ها ساخته می‌شوند:

```text
first-night/
├── pom.xml
└── src/
    ├── main/java/
    └── test/java/
```

کد برنامه در `src/main/java` است و تست‌ها در `src/test/java`. Maven این دو پوشه را از روی نامشان پیدا می‌کند، پس نام‌ها را عوض نکنید.

`pom.xml` شناسنامه‌ی پروژه است. این نسخه برای همه‌ی کارگاه‌های کتاب کافی است:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>student</groupId>
    <artifactId>first-night</artifactId>
    <version>1.0</version>

    <properties>
        <maven.compiler.release>25</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>6.1.3</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-surefire-plugin</artifactId>
                <version>3.7.0</version>
            </plugin>
        </plugins>
    </build>
</project>
```

| بخش | کارش |
| --- | --- |
| `groupId`، `artifactId`، `version` | نام و نسخه‌ی پروژه‌ی شما |
| `properties` | نسخه‌ی جاوا و نوع کدگذاری متن |
| `dependencies` | کتابخانه‌هایی که لازم دارید. `scope` با مقدار `test` یعنی فقط برای تست |
| `build` | ابزارهایی که Maven هنگام ساخت به کار می‌برد |

بعد از هر تغییر `pom.xml`، IntelliJ آیکون کوچکی برای بارگذاری دوباره نشان می‌دهد. آن را بزنید تا کتابخانه‌ها گرفته شوند. بار اول اینترنت لازم است.

دو دستوری که هر روز لازم دارید:

| دستور | کار |
| --- | --- |
| `mvn compile` | کد را کامپایل می‌کند و نتیجه را در `target/` می‌گذارد |
| `mvn test` | اول کامپایل، بعد اجرای همه‌ی تست‌ها |

آخر خروجی دنبال `BUILD SUCCESS` یا `BUILD FAILURE` بگردید. اگر ترمینال می‌گوید `mvn` را نمی‌شناسد، همین دستورها در پنجره‌ی Maven در کنار راست IntelliJ هم هستند.

::: danger
کلاسی که در `src/main/java` است نمی‌تواند از JUnit استفاده کند. اگر `import org.junit` قرمز است، اول ببینید فایل تست در پوشه‌ی درست است یا نه.
:::

## افزودن کتابخانه {#m2}

## پلاگین و اجرای JavaFX {#m3}

## ساخت jar و نصب‌کننده با jpackage {#m4}

## CI: اجرای تست با هر push در GitHub Actions {#m5}

## انتشار کتابخانه‌ی خودتان با `mvn install` {#m6}

## پروژه‌ی چندماژولی با کتابخانه‌ی ترم ۳ {#m7}

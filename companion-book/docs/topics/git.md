---
status: draft
---

# گیت و گیت‌هاب

شب امتحان، پروژه‌تان کار می‌کند. یک «تغییر کوچک» می‌دهید و دیگر کار نمی‌کند. نسخه‌ی دیشب کجاست؟ اگر جواب `project-final-2-new.zip` است، این آموزش برای شماست.

گیت (Git) برنامه‌ای است که از پروژه‌تان عکس‌های پشت‌سرهم می‌گیرد. هر وقت خواستید می‌توانید به هر عکس برگردید، دو عکس را مقایسه کنید یا کار چند نفر را کنار هم بگذارید. گیت را لینوس توروالدز در سال ۲۰۰۵ برای کد هسته‌ی لینوکس نوشت و امروز بیشتر پروژه‌های نرم‌افزاری دنیا با آن نگهداری می‌شوند.

در کل این آموزش یک فایل ساده به نام `monsters.txt` را تغییر می‌دهیم تا حواسمان فقط به گیت باشد. خروجی‌ها واقعی‌اند، ولی شناسه‌ی commitها در کامپیوتر شما فرق می‌کند.

## مخزن، `add`، `commit`، `log` {#g1}

**نصب.** در ویندوز از [git-scm.com](https://git-scm.com/downloads) بگیرید. در اوبونتو `sudo apt install git` کافی است. بعد یک بار خودتان را معرفی کنید، چون نام شما کنار هر عکس ثبت می‌شود:

```bash
git config --global user.name "Sara Ahmadi"
git config --global user.email "sara@example.com"
```

**مخزن** (repository) پوشه‌ای است که گیت مراقبش است. پوشه‌ای بسازید، داخلش بروید و گیت را روشن کنید:

```bash
git init -b main
```

فایل `monsters.txt` را با یک خط بسازید: `Zombie: 20 hp`. بعد بپرسید چه خبر است:

```text
$ git status
On branch main

No commits yet

Untracked files:
  (use "git add <file>..." to include in what will be committed)
	monsters.txt
```

`Untracked` یعنی گیت فایل را می‌بیند ولی هنوز مراقبش نیست.

عکس گرفتن دو مرحله دارد. با `add` می‌گویید **چه چیزی** در عکس باشد و با `commit` **شاتر را می‌زنید**:

```mermaid
flowchart LR
  A["پوشه‌ی کار"] -- git add --> B["آماده‌ی ثبت<br/>staging"]
  B -- git commit --> C["تاریخچه"]
```

```text
$ git add monsters.txt
$ git commit -m "Add zombie"
[main (root-commit) c1e858c] Add zombie
 1 file changed, 1 insertion(+)
```

`c1e858c` شناسه‌ی این commit است. خط `Skeleton: 15 hp` را هم به فایل اضافه کنید، دوباره `add` و `commit` بزنید و تاریخچه را ببینید. تازه‌ترین commit بالاست:

```text
$ git log --oneline
973cdff Add skeleton
c1e858c Add zombie
```

::: danger
تا وقتی commit نکرده‌اید، گیت چیزی را نگه نداشته است. ذخیره کردن فایل با `Ctrl+S` کافی نیست.
:::

**تمرین.** هیولای سومی اضافه کنید، commit بزنید و با `git log` مطمئن شوید سه commit دارید.

## گیت‌هاب: `clone`، `push`، `pull` {#g2}

تا حالا همه‌چیز روی کامپیوتر خودتان بود. گیت‌هاب سایتی است که یک نسخه از مخزن را روی اینترنت نگه می‌دارد. دو چیز را قاطی نکنید: گیت برنامه است و گیت‌هاب یکی از سایت‌هایی که با گیت کار می‌کند.

در [github.com](https://github.com) یک مخزن **خالی** بسازید، یعنی گزینه‌ی افزودن README را نزنید. بعد نشانی آن را به مخزن خودتان بدهید و تاریخچه را بفرستید:

```bash
git remote add origin https://github.com/USERNAME/monsters.git
git push -u origin main
```

`origin` نام مستعار آن نشانی است. از دفعه‌ی بعد `git push` تنها کافی است.

روی کامپیوتر دیگر، مثلاً در سایت دانشگاه، کل مخزن را با تاریخچه‌اش بگیرید:

```bash
git clone https://github.com/USERNAME/monsters.git
```

آن‌جا commit و `push` کردید؟ در خانه پیش از شروع کار تغییرها را بگیرید:

```text
$ git pull
Updating af87aec..c1b2381
Fast-forward
 monsters.txt | 1 +
 1 file changed, 1 insertion(+)
```

عادت خوب: اول `pull`، بعد کار و `commit`، آخر `push`.

::: danger
رمز، کلید و فایل‌های شخصی را هیچ‌وقت commit نکنید. وقتی `push` شد، پاک کردنش در commit بعدی کافی نیست و در تاریخچه می‌ماند.
:::

## `status`، `diff`، `.gitignore` {#g3}

پیش از هر commit دو سؤال دارید: چه فایل‌هایی عوض شده‌اند و دقیقاً کدام خط‌ها؟

اولی را `status` جواب می‌دهد و دومی را `diff`:

```text
$ git diff
--- a/monsters.txt
+++ b/monsters.txt
@@ -1 +1,2 @@
 Zombie: 20 hp
+Skeleton: 15 hp
```

خط با `+` اضافه شده و خط با `-` حذف شده است. خط بدون علامت فقط برای این است که بدانید کجای فایل هستید.

بعد از `git add`، دستور `git diff` چیزی نشان نمی‌دهد، چون فقط تغییرهای **آماده‌نشده** را نشان می‌دهد. برای دیدن چیزی که در commit بعدی می‌رود `git diff --staged` بزنید.

بعضی فایل‌ها نباید وارد گیت شوند، مثل خروجی کامپایل که هر بار از نو ساخته می‌شود. نام آن‌ها را در فایلی به نام `.gitignore` بنویسید:

```text
target/
.idea/
```

```text
$ git status --short
?? .gitignore
```

پوشه‌ی `target` دیگر در فهرست نیست. خود `.gitignore` را commit کنید.

::: danger
`.gitignore` فقط روی فایل‌هایی اثر دارد که هنوز وارد گیت نشده‌اند. اگر `target` را قبلاً commit کرده‌اید، اول `git rm -r --cached target` را بزنید.
:::

## commit کوچک و پیام خوب {#g4}

این تاریخچه را ببینید و بگویید باگ از کجا آمده است:

```text
a41c9d2 final
77b0e15 fix
0c9f3aa changes
```

حالا این یکی:

```text
a41c9d2 Stop dead monsters from attacking
77b0e15 Add armor to zombie
0c9f3aa Add skeleton with limited arrows
```

دو قاعده کافی است:

1. **هر commit یک کار.** اگر در پیام به «و» رسیدید، احتمالاً دو commit بوده است.
2. **پیام بگوید این commit چه می‌کند.** رسم رایج، فعل امری انگلیسی است: `Add`، `Fix`، `Remove`. برای امتحان، پیام را جای خالی بگذارید: «این commit را اعمال کنی، پروژه را … ».

commit کوچک در روز بد به درد می‌خورد. وقتی چیزی خراب شود، بین ده تغییر سه‌خطی گشتن خیلی راحت‌تر از گشتن در یک تغییر سیصدخطی است.

کد ناقص را هم commit نکنید. پیش از هر commit برنامه را اجرا کنید.

## شاخه: `switch` و `merge` {#g5}

می‌خواهید اژدها را امتحان کنید ولی مطمئن نیستید خوب شود. روی نسخه‌ی سالم دست نمی‌زنید و یک **شاخه** (branch) می‌سازید. شاخه خط جداگانه‌ای از commitهاست که از همین نقطه شروع می‌شود:

```text
$ git switch -c bosses
Switched to a new branch 'bosses'
```

خط `Dragon: 200 hp` را اضافه کنید، `add` و `commit` بزنید و به `main` برگردید:

```text
$ git switch main
Switched to branch 'main'
```

فایل را باز کنید. اژدها نیست! پاک نشده، در شاخه‌ی دیگر است. `git branch` شاخه‌ها را نشان می‌دهد و ستاره کنار شاخه‌ای است که در آن هستید:

```text
$ git branch
  bosses
* main
```

اژدها خوب از آب درآمد؟ روی `main` بایستید و شاخه را به آن بیاورید:

```text
$ git merge bosses
Updating c1b2381..3a45e62
Fast-forward
 monsters.txt | 1 +
$ git branch -d bosses
Deleted branch bosses (was 3a45e62).
```

`Fast-forward` یعنی `main` در این مدت تکان نخورده بود و گیت فقط آن را جلو برد. اگر اژدها بد بود، `git branch -D bosses` می‌زدید و `main` هیچ‌وقت خبردار نمی‌شد.

::: danger
همیشه پیش از `merge` ببینید روی کدام شاخه‌اید. `git merge bosses` شاخه‌ی `bosses` را به **شاخه‌ای که در آن هستید** می‌آورد.
:::

**تمرین.** دو شاخه بسازید، در هر کدام یک **فایل تازه** اضافه کنید و هر دو را merge کنید. خروجی `git log --oneline --graph` را ببینید.

## تداخل (conflict) و حل آن {#g6}

حالا دو نفر همان خط را عوض کرده‌اند. در شاخه‌ی `faster` زامبی سریع شده و در `main` جانش بیشتر شده است:

```text
$ git merge faster
Auto-merging monsters.txt
CONFLICT (content): Merge conflict in monsters.txt
Automatic merge failed; fix conflicts and then commit the result.
```

به این **تداخل** (conflict) می‌گویند. چیزی خراب نشده است. گیت دو نسخه از یک خط دارد و نمی‌داند کدام را می‌خواهید، پس از شما می‌پرسد. هر جا خط‌ها به هم نخورند، خودش کار را انجام می‌دهد.

فایل را باز کنید:

```text
<<<<<<< HEAD
Zombie: 30 hp
=======
Zombie: 20 hp, fast
>>>>>>> faster
Skeleton: 15 hp
```

- بین `<<<<<<< HEAD` و `=======` نسخه‌ی شاخه‌ای است که در آن هستید.
- بین `=======` و `>>>>>>> faster` نسخه‌ی شاخه‌ای است که دارد می‌آید.

کار شما سه قدم است:

1. این چند خط را با چیزی که **واقعاً می‌خواهید** عوض کنید و هر سه خط علامت را پاک کنید. جواب می‌تواند یکی از دو نسخه باشد یا ترکیب آن‌ها. این‌جا ترکیب می‌خواهیم: `Zombie: 30 hp, fast`.
2. برنامه و تست‌ها را اجرا کنید. پاک شدن علامت‌ها به معنی درست بودن کد نیست.
3. `git add` و `git commit` بزنید تا merge تمام شود.

```text
$ git log --oneline --graph
*   6a1554c Merge branch 'faster'
|\
| * a88f21f Make zombie fast
* | 9e4a33c Give zombie more health
|/
* 3a45e62 Add dragon
```

این‌جا دو خط واقعاً از هم جدا شده و دوباره به هم رسیده‌اند، پس برخلاف Fast-forward یک commit تازه هم ساخته شد.

هول شدید؟ تا پیش از commit نهایی، `git merge --abort` همه‌چیز را به قبل از merge برمی‌گرداند.

در IntelliJ هم هنگام تداخل پنجره‌ای باز می‌شود که دو نسخه را دو طرف و نتیجه را وسط نشان می‌دهد. کار همان کار است. بار اول دستی انجامش دهید تا بدانید آن پنجره چه می‌کند.

::: danger
اگر علامت‌های `<<<<<<<` در فایل جاوا بمانند، کد کامپایل نمی‌شود. بدتر وقتی است که در فایل متنی بمانند، چون کسی خبردار نمی‌شود. پیش از commit کل پروژه را برای `<<<<<<<` جست‌وجو کنید.
:::

**تمرین.** عمداً تداخل بسازید: در دو شاخه جان اسکلت را دو عدد متفاوت بگذارید، merge کنید و حلش کنید.

## برگشت: `restore`، `revert`، `reset`، `--amend` {#g7}

## `stash` {#g8}

## issue، pull request، بازبینی کد {#g9}

## کار تیمی: محافظت از `main`، تخته‌ی کارها {#g10}

## تگ، شماره‌ی نسخه، GitHub Release {#g11}

## `rebase` و تاریخچه‌ی تمیز {#g12}

## `blame` و `bisect` {#g13}

## داخل گیت: blob، tree، commit، و `diff` چطور کار می‌کند {#g14}

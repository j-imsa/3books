---
status: draft
---

# ۶. کلاس و شیء

در این فصل:

- سازنده
- this
- ارجاع و null
- static
- پکیج و سطح دسترسی
- کپسوله‌سازی
- record
- enum
- ArrayList در یک نگاه
- نوشتن اولین تست

## سازنده

## this

## ارجاع و null

## static

## پکیج و سطح دسترسی

## کپسوله‌سازی

```mermaid
classDiagram
  class BankAccount {
    -String owner
    -long balance
    +BankAccount(String owner)
    +deposit(long amount) void
    +getOwner() String
    +getBalance() long
  }
```

<<< @/../code/src/main/java/ch06/BankAccount.java

## record

## enum

## ArrayList در یک نگاه

## نوشتن اولین تست

## خلاصه

## تمرین‌ها

## یادداشت منابع

- Core Java, Vol. I: Fundamentals، Cay S. Horstmann
- Introduction to Java Programming and Data Structures، Y. Daniel Liang
- Java How to Program: An Objects-Natural Approach، Paul Deitel، Harvey Deitel

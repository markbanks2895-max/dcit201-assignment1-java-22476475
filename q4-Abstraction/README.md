# Student Notification Service (Abstraction)

## How to run
Requires Java 16 or later.

    javac *.java
    java NotificationTest

## Trying `new Notification(...)`
I added this line to `main`:

    Notification n = new Notification("0241234567", "Hello");

The compiler error was:

```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is declared `abstract`, so no object can be created directly from it. It has no code for `getChannel()`, `isValidRecipient()` or `getCost()`, so `send()` would have nothing to run for them. We must create a concrete subclass, such as `SmsNotification`. The variable type can still be `Notification`:

    Notification n = new SmsNotification("0241234567", "Hello");

## Why `Notification` is an abstract class
All notifications share state (`recipient` and `message`) and behaviour (the constructor, getters and `send()`). An abstract class can hold these. It can also make `send()` `final`, so every channel follows the same steps while supplying its own channel name, validation and cost. An interface cannot hold per-object fields or `final` methods.

## Why `Schedulable` is an interface
Scheduling is an optional ability, not a kind of notification. SMS and email have it, but push does not. An interface lets only those classes declare it, in addition to extending `Notification`. A class can extend only one class but can implement many interfaces.

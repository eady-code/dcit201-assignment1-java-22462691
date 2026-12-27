# DCIT 201: Assignment 1 - Object-Oriented Programming Principles in Java

- **Name:** Elim Abeiku Aduayaw
- **Student ID:** 22462691
- **Repository:** https://github.com/eady-code/dcit201-assignment1-java-22462691

## Requirements and how to run

You need Java 16 or newer because Questions 3 and 4 use pattern matching with `instanceof`.
Run each question from the repository's top-level folder:

| Question | Folder | Compile and run |
|---|---|---|
| 1 | `q1-encapsulation` | `javac *.java` then `java WalletTest` |
| 2 | `q2-inheritance` | `javac *.java` then `java VehicleTest` |
| 3 | `q3-polymorphism` | `javac *.java` then `java PayrollTest` |
| 4 | `q4-abstraction` | `javac *.java` then `java NotificationTest` |

After compiling and running a question, return to the top-level folder with `cd ..`.

---

## Question 1: Encapsulation

Encapsulation means keeping an object's data protected and controlling access to it through methods.

In the wallet example, the balance is changed through `deposit()`, `withdraw()` and `transfer()`. These methods can validate the amount, PIN and daily withdrawal limit before changing the balance. A public `setBalance()` would allow other classes to bypass those checks.

There is no `getPin()` because the PIN is private information. The wallet only needs to compare a supplied PIN with its stored PIN; other classes do not need to read it.

Keeping `balance` private also prevents outside code from changing it directly or making it inconsistent with the transaction count.

---

## Question 2: Inheritance

Inheritance allows a class to reuse and extend the features of another class. The assignment uses this hierarchy:

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

The subclasses inherit common vehicle information and behaviour from `Vehicle`, while adding features specific to each vehicle type. For example, `VipBus` extends `IntercityBus` and can add its own Wi-Fi information.

`getRegistrationNumber()` is declared `final` in `Vehicle`. A final method can be inherited, but a subclass cannot override it. This ensures that subclasses use the registration-number behaviour defined by the parent class.

---

## Question 3: Polymorphism

Polymorphism allows objects of different classes to be handled through a common parent type while still using their own implementations.

- **Compile-time polymorphism (overloading):** The `Payroll` class has two `calculateBonus()` methods with different parameter lists. Java selects the appropriate method based on the arguments supplied.
- **Run-time polymorphism (overriding):** Employee subclasses provide their own versions of methods such as `calculatePay()` and `getRole()`. When `totalPayroll()` calls `calculatePay()` through an `Employee` reference, Java runs the implementation belonging to the actual object.

This is why an `Employee[]` can contain different employee types and still produce the correct pay and role for each one. Java uses the object's actual class when deciding which overridden method to execute. This is known as dynamic method dispatch.

---

## Question 4: Abstraction

Abstraction means exposing the essential behaviour of something while hiding implementation details.

`Notification` is an abstract class because SMS, email and push notifications share common data and behaviour, such as the recipient, message and `send()` method. The subclasses provide the channel-specific implementations of methods such as `getChannel()`, `isValidRecipient()` and `getCost()`.

An abstract class cannot be instantiated directly because it is incomplete. An object must be created from a concrete subclass, such as `SmsNotification`, that implements the required abstract methods.

`Schedulable` is an interface because it describes a capability rather than a shared type with common state. SMS and email notifications implement it because they can be scheduled, while push notifications do not. A class can extend one class and implement interfaces, allowing SMS and email to be both notifications and schedulable objects.

---

## Use of AI tools

I used Claude  as a learning aid to explain the concepts and requirements in the assignment, including encapsulation, inheritance, polymorphism and abstraction. I used those explanations to help me understand the ideas behind the tasks and the decisions made in the implementation.

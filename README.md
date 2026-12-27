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

### Output

```
--- Deposits ---
Deposit 8000: true
Deposit -50: false
Deposit 0: false
--- Withdrawals ---
Withdraw 500 with wrong PIN: false
Withdraw 500 with correct PIN: true
Withdraw 0: false
Withdraw 9000 (more than balance): false
--- Transfers ---
Transfer 1000 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
--- Daily limit ---
Balance before: 6500.0
Withdraw 4000 (breaks daily limit): false
Withdraw 3500 (reaches the limit exactly): true
--- PIN change ---
Change PIN with wrong old PIN: false
Change PIN to 56 (not 4 digits): false
Change PIN to 5678: true
Withdraw 100 with old PIN: false
Withdraw 100 with new PIN: true
--- Invalid wallets ---
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
--- Final wallets ---
Ama Mensah (024****567): GHS 3000.00 | Transactions: 4
Kofi Boateng (055****543): GHS 900.00 | Transactions: 2
```

### Explanation

Encapsulation means keeping an object's data protected and controlling access to it through methods.

In the wallet example, the balance is changed through `deposit()`, `withdraw()` and `transfer()`. These methods can validate the amount, PIN and daily withdrawal limit before changing the balance. A public `setBalance()` would allow other classes to bypass those checks.

There is no `getPin()` because the PIN is private information. The wallet only needs to compare a supplied PIN with its stored PIN; other classes do not need to read it.

If `balance` were public, any class could write `wallet.balance = 1000000;` or make it negative, without a PIN and without the daily limit being checked.

Keeping `balance` private also prevents outside code from changing it directly or making it inconsistent with the transaction count.

---

## Question 2: Inheritance

### Output

```
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 35.00

Reg: GT-2345-23 | Capacity: 18 | Route: Madina - Circle
Fare for 20 km: GHS 19.00

Reg: GE-3456-22 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GN-4567-21 | Capacity: 4 | A/C: No
Fare for 20 km: GHS 40.00

Reg: AS-5678-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 70.00

Reg: GW-6789-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 105.00

Registration: AS-5678-24
Capacity: 50
Company: STC
```

### Explanation

Inheritance allows a class to reuse and extend the features of another class. The assignment uses this hierarchy:

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

The subclasses inherit common vehicle information and behaviour from `Vehicle`, while adding features specific to each vehicle type. For example, `VipBus` extends `IntercityBus` and can add its own Wi-Fi information.

### Trying to override getRegistrationNumber() in Taxi

I added this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```

The compiler gave this error:

```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`. A final method can be inherited, but a subclass cannot override it. This ensures that subclasses use the registration-number behaviour defined by the parent class.

---

## Question 3: Polymorphism

### Output

```
--- Staff ---
S001 | Akosua Darko | Salaried | GHS 4500.00
S002 | Kwame Asante | Hourly | GHS 3500.00
S003 | Efua Quaye | Commission | GHS 2750.00
S004 | Yaw Owusu | Intern | GHS 1200.00

Total payroll: GHS 11950.00

--- Bonus for Akosua Darko ---
Default bonus (10%): GHS 450.00
Bonus at 15%: GHS 675.00

--- Descriptions ---
Akosua Darko is on a fixed amount of GHS 4500.00
Kwame Asante worked 170.0 hours
Efua Quaye sold goods worth GHS 15000.00
Yaw Owusu is on a fixed amount of GHS 1200.00

--- Hourly worker with no extra hours ---
S005 | Abena Osei | Hourly | GHS 3200.00
```

### Explanation

Polymorphism allows objects of different classes to be handled through a common parent type while still using their own implementations.

- **Compile-time polymorphism (overloading):** The `Payroll` class has two `calculateBonus()` methods with different parameter lists. Java selects the appropriate method based on the arguments supplied.
- **Run-time polymorphism (overriding):** Employee subclasses provide their own versions of methods such as `calculatePay()` and `getRole()`. When `totalPayroll()` calls `calculatePay()` through an `Employee` reference, Java runs the implementation belonging to the actual object.

This is why an `Employee[]` can contain different employee types and still produce the correct pay and role for each one. Java uses the object's actual class when deciding which overridden method to execute. This is known as dynamic method dispatch.

---

## Question 4: Abstraction

### Output

```
Long SMS length: 198 characters

--- Send all ---
SMS to 0241234567: Lecture starts at 9am (GHS 0.05)
SMS to 0559876543: Dear student, the DCIT 201 lab... (GHS 0.10)
FAILED: invalid SMS recipient 12345
Email to ama@st.ug.edu.gh: Your assignment 1 results have... (GHS 0.00)
FAILED: invalid Email recipient kofi.ug.edu.gh
Push to tok_abc12345: Registration closes on Friday (GHS 0.00)
FAILED: invalid Push recipient tok_abc
Total cost: GHS 0.15

--- Schedule all ---
SMS to 0241234567 scheduled for 2027-01-15 08:00
SMS to 0559876543 scheduled for 2027-01-15 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 08:00
```

### Explanation

Abstraction means exposing the essential behaviour of something while hiding implementation details.

`Notification` is an abstract class because SMS, email and push notifications share common data and behaviour, such as the recipient, message and `send()` method. The subclasses provide the channel-specific implementations of methods such as `getChannel()`, `isValidRecipient()` and `getCost()`.

### Trying new Notification(...) in main

I added this line at the start of `main` in `NotificationTest`:

```java
Notification n = new Notification("0241234567", "Hello");
```

The compiler gave this error:

```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

An abstract class cannot be instantiated directly because it is incomplete. An object must be created from a concrete subclass, such as `SmsNotification`, that implements the required abstract methods.

`Schedulable` is an interface because it describes a capability rather than a shared type with common state. SMS and email notifications implement it because they can be scheduled, while push notifications do not. A class can extend one class and implement interfaces, allowing SMS and email to be both notifications and schedulable objects.

---

## Use of AI tools
I used Claude  as a learning aid to explain the concepts and requirements in the assignment, including encapsulation, inheritance, polymorphism and abstraction. I used those explanations to help me understand the ideas behind the tasks and the decisions made in the implementation.

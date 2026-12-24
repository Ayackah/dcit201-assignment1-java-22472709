# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

| | |
|---|---|
| **Name** | Ackah Anthony Yamekeh |
| **Student ID** | 22472709 |
| **Repository** | https://github.com/Ayackah/dcit201-assignment1-java-22472709 |

## Contents

1. [How to run each question](#how-to-run-each-question)
2. [Q1: Encapsulation (Mobile Money Wallet)](#q1-encapsulation-mobile-money-wallet)
3. [Q2: Inheritance (Transport Fares)](#q2-inheritance-transport-fares)
4. [Q3: Polymorphism (Staff Payroll)](#q3-polymorphism-staff-payroll)
5. [Q4: Abstraction (Student Notification Service)](#q4-abstraction-student-notification-service)
6. [AI tool statement](#ai-tool-statement)

## How to run each question

Every question compiles and runs on its own. Open a terminal inside the question's folder, then compile and run:

| Question | Folder | Commands |
|---|---|---|
| Q1 Encapsulation | `q1-encapsulation` | `javac *.java` then `java WalletTest` |
| Q2 Inheritance | `q2-inheritance` | `javac *.java` then `java VehicleTest` |
| Q3 Polymorphism | `q3-polymorphism` | `javac *.java` then `java PayrollTest` |
| Q4 Abstraction | `q4-abstraction` | `javac *.java` then `java NotificationTest` |

Example:

```text
cd q1-encapsulation
javac *.java
java WalletTest
```

No question uses a `package` statement. Compiled `.class` files are excluded by `.gitignore`.

---

## Q1: Encapsulation (Mobile Money Wallet)

### Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Successful withdrawal: true
Transfer: true
Ama balance after transfer: 4500.0
Kojo balance after transfer: 500.0
More than balance: false
Over daily limit: false
PIN change: true
Transfer to same wallet: false
Transfer to null: false
PIN change with wrong old PIN: false
Withdrawal with old PIN: false
Withdrawal with new PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0.

Final wallets:
Ama Mensah (024****567): GHS 4400.00
Kojo Asare (055****567): GHS 500.00
```

### Why there is no `setBalance()` and no `getPin()`

The `MoMoWallet` class uses encapsulation to protect its data.

- **No `setBalance()`:** the balance should change only through `deposit()`, `withdraw()` and `transfer()`. These methods check the amounts, the PIN and the daily limit.
- **No `getPin()`:** the PIN is confidential. Returning it could expose it to other parts of the program.
- **If `balance` were public:** anyone could change it directly, for example `wallet.balance = -5000;`. This would bypass the validation, the daily limit and the transaction counting.

Keeping these fields private protects the wallet from unauthorized changes and accidental errors.

---

## Q2: Inheritance (Transport Fares)

### Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Accra - Tema
Fare for 20 km: GHS 21.00

Reg: GT-5678-24 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 48.00

Reg: AS-2345-24 | Capacity: 45 | Company: City Express
Fare for 20 km: GHS 50.00

Reg: GR-6789-24 | Capacity: 30 | Company: Royal Travel | Wi-Fi: true
Fare for 20 km: GHS 90.00

Reg: GR-0001-24 | Capacity: 12
Fare for 20 km: GHS 35.00
```

### Class hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Attempting to override `getRegistrationNumber()` in `Taxi`

I added this method to `Taxi` in a separate scratch copy and compiled it with Java 21:

```java
@Override
public String getRegistrationNumber() {
    return "Taxi";
}
```

Compiler error:

```text
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation:** in `Vehicle`, the method is declared as `public final String getRegistrationNumber()`. The `final` keyword stops any subclass from overriding it, so the compiler refuses. `Taxi` can still use the inherited method as it is.

---

## Q3: Polymorphism (Staff Payroll)

### Output

```text
E001 | Ama Mensah | Salaried | Pay: GHS 3000.00
E002 | Kojo Asare | Hourly | Pay: GHS 3800.00
E003 | Efua Boateng | Commission | Pay: GHS 2500.00
E004 | Kofi Owusu | Intern | Pay: GHS 1200.00
Total payroll: GHS 10500.00
Bonus (10%): GHS 300.00
Bonus (15%): GHS 450.00
Ama Mensah is on a fixed amount.
Kojo Asare worked 180.0 hours.
Efua Boateng sold GHS 10000.0.
Kofi Owusu is on a fixed amount.
```

### Compile-time polymorphism

Method **overloading** in the `Payroll` class is compile-time polymorphism:

```java
public static double calculateBonus(Employee e) {
    return calculateBonus(e, 10);
}

public static double calculateBonus(Employee e, double percent) {
    return e.calculatePay() * percent / 100;
}
```

The compiler chooses which version to call from the arguments given:

```java
Payroll.calculateBonus(staff[0]);     // 10% bonus
Payroll.calculateBonus(staff[0], 15); // 15% bonus
```

### Run-time polymorphism

Method **overriding** is run-time polymorphism. `HourlyEmployee`, `CommissionEmployee` and `Intern` override `getRole()`, and the first two also override `calculatePay()`.

```java
Employee[] staff = new Employee[4];

staff[0] = new Employee("Ama", "E001", 3000);
staff[1] = new HourlyEmployee("Kojo", "E002", 20, 180);
staff[2] = new CommissionEmployee("Efua", "E003", 2000, 10000, 0.05);
staff[3] = new Intern("Kofi", "E004");

for (int i = 0; i < staff.length; i++) {
    System.out.println(staff[i]);
}
```

### Why each employee prints the correct role

Although the array type is `Employee[]`, each element keeps its actual class. `Employee.toString()` calls `getRole()` and `calculatePay()`, so Java chooses the overridden version that belongs to the real object at run time.

| Object | Role printed |
|---|---|
| Employee | Salaried |
| HourlyEmployee | Hourly |
| CommissionEmployee | Commission |
| Intern | Intern |

The intern inherits `calculatePay()` and receives the fixed stipend of GHS 1,200.

---

## Q4: Abstraction (Student Notification Service)

### Output

```text
SMS | To: 0241234567 | Message: Your exam starts at 9 AM. | Cost: GHS 0.05
Email | To: ama@example.com | Message: Your results are ready. | Cost: GHS 0.00
Push | To: tok_12345678 | Message: Class starts soon. | Cost: GHS 0.00
Failed: Invalid recipient 12345
SMS | To: 0551234567 | Message: Dear student, the registration... | Cost: GHS 0.10
Total cost: GHS 0.15
Scheduled notifications
SMS scheduled for 0241234567 at 2026-12-22 09:00
Email scheduled for ama@example.com at 2026-12-22 09:00
SMS scheduled for 0551234567 at 2026-12-22 09:00
SMS scheduled for 0241234567 at 2026-12-30 09:00
Email scheduled for ama@example.com at 2026-12-30 09:00
SMS scheduled for 0551234567 at 2026-12-30 09:00
```

### Attempting `new Notification(...)`

I compiled this statement in a separate scratch file with Java 21:

```java
Notification notice = new Notification("0241234567", "Hello");
```

Compiler error:

```text
Bad.java:3: error: Notification is abstract; cannot be instantiated
        Notification notice = new Notification("0241234567", "Hello");
                              ^
1 error
```

**Explanation:** `Notification` is an abstract class. It declares abstract methods (`getChannel()`, `isValidRecipient()` and `getCost()`) that have no body, so an object made directly from it would have methods that cannot run. Java therefore does not allow it. An object can only be created from a concrete subclass:

```java
Notification notice = new SmsNotification("0241234567", "Hello");
```

### Why `Notification` is an abstract class and `Schedulable` is an interface

| `Notification` (abstract class) | `Schedulable` (interface) |
|---|---|
| Stores the recipient and the message. | Defines only the `schedule()` method. |
| Provides a constructor and getters. | Describes a **capability** that a class can have. |
| Provides the shared `send()` method. | Lets SMS and email notifications support scheduling. |
| Requires subclasses to implement the channel-specific methods. | Push notifications do not implement it. |

`Notification` is the shared structure and code that **every** notification has, so it is an abstract class. `Schedulable` is an ability that only **some** notifications have, so it is an interface that those classes choose to implement.

---

## AI tool statement

I used an AI tool, Claude (made by Anthropic), while working on this assignment.

- It explained concepts to me and helped me set up Git and GitHub.
- It reviewed and tested my code and pointed out mistakes and requirements I had missed.
- Some parts of the code, especially syntax, were suggested by AI. I then simplified them myself.
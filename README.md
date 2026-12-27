# DCIT 201 Assignment 1 — Java OOP

**Name:** Nsiah Priscilla Owusuwaa  
**Student ID:** 22450985  
**Public repository:** https://github.com/owusuwaap70-afk/dcit201-assignment1-java-22450985

## Requirements
- Java 16 or later.
- Open a terminal in the relevant question folder.
- Compile with `javac *.java` and run the test class shown below.

## Question 1 — Encapsulation
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```
The test covers valid and invalid deposits, wrong and correct PIN withdrawals, transfer, insufficient balance, daily limit, PIN change, invalid phone number, and final wallet balances.

**Output:**
```
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer to Kojo: true
Withdrawal above balance: false
Withdrawal breaking daily limit: false
Change PIN: true
Invalid phone caught: Phone number must be 10 digits and start with 0.

Final wallets:
Ama Mensah (024****567): GHS 5500.00
Kojo Asare (055****321): GHS 1000.00
```

**README answer:** `balance` has no setter because changes must pass through methods that enforce wallet rules. There is no PIN getter because revealing a PIN would expose a security credential. If `balance` were public, outside code could change it to an invalid value, bypass withdrawal limits, or make the balance inconsistent with the transaction history.

## Question 2 — Inheritance

## Question 3 — Polymorphism

## Question 4 — Abstraction

## AI statement
I used Claude to guide me through GitHub and Git commands, explain the
assignment, give examples, check my screenshots and organise this README.
## Question 2 — Inheritance
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```
The test stores each vehicle type in a `Vehicle[]` and prints details and the fare for a 20 km journey.

**Output:**
```text
Reg: GR-1000-26 | Capacity: 20
Fare for 20 km: GHS 35.00

Reg: GR-1234-24 | Capacity: 15 | Route: Legon - Madina
Fare for 20 km: GHS 19.00

Reg: GR-2222-25 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 45.60

Reg: GR-3333-25 | Capacity: 45 | Company: ABC Transport
Fare for 20 km: GHS 50.00

Reg: GR-4444-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 97.50
```

**Class hierarchy:**
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**Final-method experiment:** `getRegistrationNumber()` is declared `final` in `Vehicle`, so `Taxi` cannot override it.

```text
(paste your real compiler error here)
```Taxi.java:21: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public final String getRegistrationNumber() {
                        ^
  overridden method is final
Taxi.java:22: error: registrationNumber has private access in Vehicle
        return registrationNumber;
               ^
2 errors
```
## Question 3 — Polymorphism
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```
The test prints all employees, total payroll, both bonus method forms, and a description for each employee.

**README answer:** Compile-time polymorphism is shown by the overloaded `calculateBonus` methods, where the compiler selects a method based on its arguments. Run-time polymorphism is shown when methods such as `calculatePay()` and `getRole()` are overridden and selected according to the actual object at run time. Although the array type is `Employee[]`, each element refers to a subclass object, so the overridden method for that object's class runs.

**Output:**
```text
ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
ID: ST002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 5250.00
ID: ST003 | Name: Esi Boateng | Role: Commission | Pay: GHS 3000.00
ID: ST004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.00

Total payroll: GHS 14450.00
10% bonus for Ama Mensah: GHS 500.00
15% bonus for Ama Mensah: GHS 750.00

Descriptions:
Ama Mensah receives a fixed monthly salary.
Kojo Asare worked 170.0 hours.
Esi Boateng recorded sales of GHS 10000.00.
Yaw Owusu receives a fixed stipend.
```
## Question 4 — Abstraction
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```
The test includes SMS, email, push, an invalid recipient, and an SMS longer than 160 characters.

**Output:**
```text
Sending notifications:
SMS to 0241234567 | Message: Your registration has been com... | Cost: GHS 0.05
Email to student@example.com | Message: Your course registration detai... | Cost: GHS 0.00
Push notification to tok_123456789 | Message: You have a new notice from the... | Cost: GHS 0.00
FAILED: Invalid recipient for SMS.
SMS to 0557654321 | Message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: GHS 0.10

Total cost of valid notifications: GHS 0.15

Scheduling eligible notifications:
SMS scheduled for 2026-12-25 09:00 to 0241234567
Email scheduled for 2026-12-25 09:00 to student@example.com
SMS scheduled for 2026-12-25 09:00 to 0557654321
```

**README answer:** `Notification` is abstract because it represents a general notification and leaves channel-specific behavior to subclasses. It cannot be instantiated directly. `Schedulable` is an interface because it describes an optional capability: SMS and email can be scheduled, while push notifications are not schedulable in this assignment.

If you try `new Notification("someone", "hello")`, compilation fails because `Notification` is abstract and its abstract methods have no implementation in the base class.

**Compiler error:**
```text
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        new Notification("someone", "hello");
        ^
1 error
```
# dcit201-assignment1-java-22484544
DCIT201 Assignment1-Java
https://github.com/samuelkwabenafrimpong8/dcit201-assignment1-java-22484544
# DCIT201 Assignment 1 – Object-Oriented Programming in Java

## Student Information
  Full Name: FRIMPONG SAMUEL KWABENA 
  Student ID: 22484544
- **Course:** DCIT201 – Programming 1

## GitHub Repository
(https://github.com/samuelkwabenafrimpong8/dcit201-assignment1-java-22484544)

## Project Structure
- `q1-encapsulation/` – Mobile Money Wallet
- `q2-inheritance/` – Inheritance
- `q3-polymorphism/` – Polymorphism
- `q4-abstraction/` – Abstraction

## How to Run Each Question

### Question 1 – Encapsulation
1. Open the `q1-encapsulation` folder.
2. Open a terminal in that folder.
3. Compile using `javac *.java`.
4. Run using `java WalletTest`.

## Question 1 – Output
true
false
true
true
Invalid phone number
Nanah (054****898): GHS 1500.00
Kay (054****703): GHS 0.00

**1. Why should setBalance() not be provided?*
setBalance() should not be provided because it would allow other classes to change the wallet balance directly. This could lead to unauthorized changes and incorrect balances. The balance should only change through controlled methods such as deposit() and withdraw().

**2. Why should getPin() not be provided?*
getPin() should not be provided because the PIN is confidential information. Allowing other classes to retrieve it could expose the wallet owner's security details.

**3. What could happen if balance were public?*
If balance were public, any class could access and modify it directly without following the wallet's rules. This could result in incorrect financial records and security problems.

### Question 2 – Inheritance
1. Open the `q2-inheritance` folder.
2. Open a terminal in that folder.
3. Compile using `javac *.java`.
4. Run using `java VehicleTest`

 ## Outcome
 Reg: GR12347 | Capacity: 16 Route: Madina
Fare for 20 km: GHS 316.0
--------------------------------
Reg: GA1467 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 60.0
--------------------------------
Reg: AD 236788 | Capacity: 81 | Company: STC
Fare for 20 km: GHS 130.0
--------------------------------
Reg: BA 3671 | Capacity: 90 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 225.0
--------------------------------

### Q2 – Inheritance

**1. What is inheritance, and how is it used in this program?**
Inheritance is a Java concept that allows one class to acquire the properties and methods of another class. In this program, `Vehicle` is the parent class, while `Trotro`, `Taxi`, and `IntercityBus` inherit from it. `VipBus` inherits from `IntercityBus`. This reduces code duplication and makes the program easier to maintain.

**2. Why is the `super` keyword used?**
The `super` keyword is used to access members of a parent class. In this program, it calls the parent constructor to initialize shared vehicle information and allows subclasses to use inherited methods such as `calculateFare()`.

**3. Why is `calculateFare()` overridden in some subclasses?**
The method is overridden because different types of vehicles have different fare calculations. For example, a trotro uses a different rate per kilometre, while an air-conditioned taxi applies an additional charge. This allows each vehicle type to calculate fares according to its own rules.


### Question 3 – Polymorphism
1. Open the `q3-polymorphism` folder.
2. Open a terminal in that folder.
3. Compile using `javac *.java`.
4. Run using `java PayrollTest`

### Q3 – Polymorphism Output
Staff ID: UG001 Name: Kwame Mensah Role: Salaried Pay: 5000.0
Salaried employee

Staff ID: UG002 Name: Ama Boateng Role: Hourly Pay: 3800.0
Hours worked: 180.0

Staff ID: UG003 Name: Kofi Asare Role: Commission Pay: 4000.0
Sales total: GHS 10000.0

Staff ID: UG004 Name: Akosua Owusu Role: Intern Pay: 1200.0
Fixed stipend: GHS 1200.00

Total Payroll: GHS 14000.0
Default Bonus: GHS 500.0
15% Bonus: GHS 750.0

**1. What is polymorphism?**
Polymorphism is an object-oriented programming concept that allows one method or reference to behave differently depending on the object or arguments involved.

**2. Explain compile-time polymorphism in your program.**
Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class. The `calculateBonus()` method has two versions: one accepts an `Employee` object, while the other accepts an `Employee` object and a percentage. Java determines which method to call based on the arguments supplied.

**3. Explain runtime polymorphism in your program.**
Runtime polymorphism is demonstrated through method overriding. The `Employee` array stores different employee objects, including `HourlyEmployee`, `CommissionEmployee`, and `Intern`. When `calculatePay()` or `getRole()` is called, Java executes the version belonging to the actual object.


## Question 4 – Abstraction
1. Open the `q4-abstraction` folder.
2. Open a terminal in that folder.
3. Compile using `javac *.java`.
4. Run using `java NotificationTest`

## Outcome
Channel: SMS | Recipient: 0241234567 | Message: Your registration was successf... | Cost: GHS 0.05
Failure: Invalid recipient
Channel: SMS | Recipient: 0551234567 | Message: This is a long student notific... | Cost: GHS 0.1
Channel: Email | Recipient: student@example.com | Message: Your examination timetable is ... | Cost: GHS 0.0
Channel: Push | Recipient: tok_12345678 | Message: You have a new announcement. | Cost: GHS 0.0

Total Cost: GHS 0.15

Scheduling Notifications:
SMS scheduled for 2027-01-05 09:00
SMS scheduled for 2027-01-05 09:00
Email scheduled for 2027-01-05 09:00

**1. What happens when you try to instantiate an abstract class?**
When I tried to create an object directly from the abstract `Notification` class, the Java compiler produced an error. This happens because an abstract class cannot be instantiated directly. It is designed to serve as a parent class for other classes. Objects can instead be created from its concrete subclasses, such as `SmsNotification`, `EmailNotification`, and `PushNotification`.

**2. Why did you use an abstract class and an interface?**
I used an abstract class called `Notification` because SMS, email, and push notifications share common properties and behaviours. It contains the recipient, message, constructor, getters, and the final `send()` method. It also declares abstract methods that each notification type must implement.

I used the `Schedulable` interface to define a scheduling behaviour that can be implemented by notification classes that support scheduling. `SmsNotification` and `EmailNotification` implement this interface, while `PushNotification` does not. This makes the program more organized, reusable, and flexible.

## AI Usage Statement
ChatGPT was used as a learning support tool during this assignment to explain object-oriented programming concepts, interpret Java compiler errors, and review and debug code that I wrote. The implementation and final code were written and tested by me. I reviewed the suggestions and made the necessary corrections.

## Commit History
The project was developed through multiple commits documenting the progress of each question.

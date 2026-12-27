# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Name:** Anastasia Akwaako Sakyi  
**Student ID:** 22482932  
**Repository:** https://github.com/@akwaako/dcit201-assignment1-java-22482932

## Question 1: Encapsulation

### How to run


cd q1-encapsulation
javac *.java
java WalletTest


### Output


Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws more than balance: false
Withdraw that breaks daily limit: false
Change PIN with wrong old PIN: false
Change PIN to 3 digits: false
Change PIN correctly: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama's transactions: 3
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
```

### Answers

**Why there is no setBalance() and no getPin():** the balance should only change through deposit, withdraw and transfer, because these check the rules (positive amount, correct PIN, enough money, daily limit). A setBalance() would let any code skip these checks. A getPin() would let any code read the PIN and use it to withdraw money.

**If balance were public:** other code could write `wallet.balance = 1000000;` or set it to a negative number. Money could be created or removed without a PIN, without the daily limit and without being counted as a transaction.

## Question 2: Inheritance

### How to run


cd q2-inheritance
javac *.java
java VehicleTest
```

### Output


Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-3456-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
Reg: GT-1111-23 | Capacity: 4 | A/C: No
35.0
```


### Answers

**Class hierarchy**


Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

**Compiler error when Taxi overrides getRegistrationNumber()**

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

The method is declared `final` in Vehicle, so no subclass is allowed to override it. This guarantees that every vehicle returns its registration number the same way.

## Question 3: Polymorphism

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Asante | Hourly | GHS 3500.00
C003 | Efua Arthur | Commission | GHS 2500.00
I004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11200.00
Default bonus for Akosua Owusu: GHS 400.00
15% bonus for Akosua Owusu: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Arthur sold GHS 20000.00
Kwame Addo is on a fixed amount
```

### Answers

**Compile-time polymorphism:** the two overloaded `calculateBonus` methods in Payroll. They have the same name but different parameters, and the compiler chooses one from the arguments.

**Run-time polymorphism:** the overridden `calculatePay()` and `getRole()` methods in the subclasses, called from `toString()`, `totalPayroll()` and `calculateBonus()`.

**Why each employee prints the correct role:** the array type `Employee[]` only decides which methods we are allowed to call. When the program runs, Java looks at the actual object in each position and runs that class's version of the method (dynamic binding).

## Question 4: Abstraction

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
SMS to 0241234567: Lectures resume on Monday. (GHS 0.05)
Email to student@st.ug.edu.gh: Your results have been release... (GHS 0.00)
Push to tok_abc12345: Library closes at 9pm today. (GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-10 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-10 08:00
SMS to 0209876543 scheduled for 2027-01-10 08:00
```

### Answers

**Compiler error for new Notification(...) in main**

```
NotificationTest.java:11: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

Notification is abstract: it has methods with no body (getChannel, isValidRecipient, getCost), so Java cannot create an object of it. We create a subclass such as SmsNotification instead.

**Why an abstract class and an interface:** Notification is an abstract class because all notifications share data (recipient, message) and code (send()), which an abstract class can hold for its subclasses. Schedulable is an interface because it describes an extra ability that only some channels have. SMS and email implement it, but push does not. A class can extend only one class but can implement interfaces in addition.

## Use of AI

I used AI as a supporting learning tool throughout the assignment. It helped me understand the problem requirements, explore possible approaches to solving the programming tasks, and clarify certain programming concepts. I also used to identify areas that required improvement.
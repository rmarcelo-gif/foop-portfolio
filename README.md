# Rafi Marcelo: FOOP Portfolio
> A Compilation of Java programming files in FOOP

---

## Contents
* [01 - Java Basics](./01-Java-Basics)
* [02 - Control Structures](./02-Control-Structures)
* [03 - Methods and Arrays](./03-Methods-and-Arrays)
* [04 - Classes and Objects](./04-Classes-and-Objects)
* [05 - Inheritance](./05-Inheritance)

---

## Programs Overview

| Topic | Program | Description |
| :--- | :--- | :--- |
| 01 - Java Basics | [`Marcelo.java`](./01-Java-Basics/Marcelo.java) | Introductory Hello World output program |
| 01 - Java Basics | [`Marcelo Profile.java`](./01-Java-Basics/Marcelo_Profile.java) | Displays student profile details using variables and constants |
| 01 - Java Basics | [`Marcelo_TimeAndAverage.java`](./01-Java-Basics/Marcelo_TimeAndAverage.java) | Converts seconds into hours/minutes/seconds and computes score average |
| 01 - Java Basics | [`Marcelo_Apo.java`](./01-Java-Basics/Marcelo_Apo.java) | Formats Mount Apo height in meters and feet using `printf` |
| 01 - Java Basics | [`Marcelo_Grade.java`](./01-Java-Basics/Marcelo_Grade.java) | Calculates pre-exam grade, target exam score, and highest possible grade |
| 01 - Java Basics | [`Marcelo_BMI.java`](./01-Java-Basics/Marcelo_BMI.java) | Computes Body Mass Index and checks normal range |
| 01 - Java Basics | [`Marcelo_Shirt.java`](./01-Java-Basics/Marcelo_Shirt.java) | Calculates shirt packs, loose shirts, total cost, and balance |
| 01 - Java Basics | [`Marcelo_Samal.java`](./01-Java-Basics/Marcelo_Samal.java) | Computes day trip expenses and budget status for Samal Island |
| 02 - Control Structures | [`Marcelo_Jeepney.java`](./02-Control-Structures/Marcelo_Jeepney.java) | Displays jeepney route, minimum fare, and seating capacity |
| 02 - Control Structures | [`Marcelo_Allowance.java`](./02-Control-Structures/Marcelo_Allowance.java) | Calculates daily school allowance from weekly allowance |
| 02 - Control Structures | [`Marcelo_Change.java`](./02-Control-Structures/Marcelo_Change.java) | Computes total purchase cost and customer change |
| 02 - Control Structures | [`Marcelo_PassFail.java`](./02-Control-Structures/Marcelo_PassFail.java) | Evaluates passing or failing remarks using `if-else` |
| 02 - Control Structures | [`Marcelo_Discount.java`](./02-Control-Structures/Marcelo_Discount.java) | Applies 20% fare discount based on passenger type |
| 02 - Control Structures | [`Marcelo_ReportCard.java`](./02-Control-Structures/Marcelo_ReportCard.java) | Evaluates quarter average, DepEd descriptor, and academic honors |
| 02 - Control Structures | [`Marcelo_LibraryFine.java`](./02-Control-Structures/Marcelo_LibraryFine.java) | Computes overdue library fines and borrowing status |
| 02 - Control Structures | [`Marcelo_MealOrder.java`](./02-Control-Structures/Marcelo_MealOrder.java) | Processes canteen meal selection and total cost using `switch` |
| 02 - Control Structures | [`Marcelo_StepTracker.java`](./02-Control-Structures/Marcelo_StepTracker.java) | Tracks daily steps, average steps, and 10,000-step goal days |
| 02 - Control Structures | [`Marcelo_TuronSales.java`](./02-Control-Structures/Marcelo_TuronSales.java) | Tracks daily turon sales, revenue, average, and sold-out days |
| 02 - Control Structures | [`Marcelo_SavingsGoal.java`](./02-Control-Structures/Marcelo_SavingsGoal.java) | Calculates weeks needed to reach a savings goal using `while` |
| 02 - Control Structures | [`Marcelo_EWallet.java`](./02-Control-Structures/Marcelo_EWallet.java) | Menu-driven E-Wallet with cash-in, payment, and balance inquiry |
| 02 - Control Structures | [`Marcelo_SeatPlan.java`](./02-Control-Structures/Marcelo_SeatPlan.java) | Generates a numbered classroom seat plan using nested loops |
| 02 - Control Structures | [`Marcelo_Condo.java`](./02-Control-Structures/Marcelo_Condo.java) | Lists condo unit numbers across floors while skipping floor 13 |
| 02 - Control Structures | [`Marcelo_Workout.java`](./02-Control-Structures/Marcelo_Workout.java) | Counts workout repetitions per set and total reps using nested loops |
| 03 - Methods and Arrays | [`Marcelo_ArrayHandsOn.java`](./03-Methods-and-Arrays/Marcelo_ArrayHandsOn.java) | Stores five favorite numbers in an array and prints them using a loop |
| 03 - Methods and Arrays | [`Marcelo_GradeClass.java`](./03-Methods-and-Arrays/Marcelo_GradeClass.java) | Counts passing and failing grades from user input |
| 04 - Classes and Objects | [`CoopItem.java`](./04-Classes-and-Objects/CoopItem.java) | Blueprint class for school coop items with encapsulation and validation |
| 04 - Classes and Objects | [`Main.java`](./04-Classes-and-Objects/Main.java) | Driver program demonstrating `CoopItem` instantiation and price updates |
| 05 - Inheritance | [`CoopItem.java`](./05-Inheritance/CoopItem.java) | Superclass defining shared coop item name, price, and display logic |
| 05 - Inheritance | [`Uniform.java`](./05-Inheritance/Uniform.java) | Subclass extending `CoopItem` with size validation (`S`, `M`, `L`, `XL`) |
| 05 - Inheritance | [`Book.java`](./05-Inheritance/Book.java) | Subclass extending `CoopItem` with an `author` field and overridden `showInfo()` |


---

## Topic Reflections

### Java Basics
* **What I learned:** I learned how to declare variables with data types such as `String`, `int` and `double` and also accept user input with `Scanner`.
* **What was hard and what helped:** Getting the exact spacing and decimal formatting in `Marcelo_Samal.java` and `Marcelo_Shirt.java` was tricky at first, especially when handling `sc.nextLine()` after `nextInt()` in the program process. Checking different inputs and format specifiers like `%s` and `%.2f` helped me solve it.
* **My best program:** [`Marcelo_Samal.java`](./01-Java-Basics/Marcelo_Samal.java) — It combines user input, constants, arithmetic calculations, time conversion, and aligned table formatting in one practical program.

### Control Structures
* **What I learned:** I learned how to control program flow using `if-else` and `switch` statements for decision-making, as well as `for`, `while`, and nested loops for repeating tasks and generating organized patterns.
* **What was hard and what helped:** Making nested loops in `Marcelo_SeatPlan.java`, `Marcelo_Condo.java`, and `Marcelo_Workout.java` along with control loop conditions and `break`/`continue` statements in `Marcelo_EWallet.java` was challenging at first. Outlining the outer and inner loop counters step by step helped me get the exact row and column outputs.
* **My best program:** [`Marcelo_EWallet.java`](./02-Control-Structures/Marcelo_EWallet.java) — It combines a `while` loop, a `switch` menu, conditional balance validation, and formatted currency output in an interactive program.

### Methods and Arrays
* **What I learned:** I learned how to declare and initialize one-dimensional arrays, store user inputs by index using `for` loops, and process collections of values cleanly.
* **What was hard and what helped:** Keeping track of zero-based array indexing (`0` to `length - 1`) without causing an `ArrayIndexOutOfBoundsException` took careful attention at first. Typing out the loop bounds on paper and testing with example inputs helped make array traversal straightforward.
* **My best program:** [`Marcelo_ArrayHandsOn.java`](./03-Methods-and-Arrays/Marcelo_ArrayHandsOn.java) — It demonstrates clean array creation, input collection, and formatted loop output.

### Classes and Objects
* **What I learned:** I learned how to make custom classes with `private` attributes, write configurable constructors, and use getters and setters with input validation to protect object data.
* **What was hard and what helped:** Understanding how two separate `.java` files `CoopItem.java` and `Main.java` communicate through object instantiation and method calls took practice at first. Tracing how `this` refers to the current object's fields helped make constructors and setters clear.
* **My best program:** [`CoopItem.java`](./04-Classes-and-Objects/CoopItem.java) — It models a real-world school cooperative item with clean encapsulation, validated price updates, and formatted output.

### Inheritance
* **What I learned:** I learned how subclasses uses attributes and methods from a superclass using `extends`, how `super()` starts parent fields, and how `@Override` customizes inherited behavior appropriately.
* **What was hard and what helped:** Writing multiple conditions, string validation in `Uniform.setSize()` and matching exact error output strings required careful attention to syntax and curly braces. Breaking each class into its own file and reusing `super.showInfo()` kept the code organized and easy to debug.
* **My best program:** [`Uniform.java`](./05-Inheritance/Uniform.java) — It builds directly on `CoopItem` while enforcing valid size rules and overriding `showInfo()` cleanly.

---

## Final Reflection: Did Pre-CS help me choose my college course?
Yes, taking Fundamentals of Object-Oriented Programming in Pre-CS gave me realistic hands-on experience with how software and problem-solving actually work in computing courses. Building programs step by step—from basic console output and loops to arrays, encapsulated classes, and inheritance—helped me see how larger systems are structured and debugged. Even though a computing course is not my number one choice—especially given the challenges of handling errors, tracing code sequences, and figuring out how the code produces the exact output—this experience still gave me a clearer understanding of what programming involves and helped me make a more informed decision about my college path.

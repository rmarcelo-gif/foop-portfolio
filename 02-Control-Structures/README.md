# 02 - Control Structures

This folder contains Java programs applying conditional statements (`if`, `if-else`, `else-if`, `switch`) and repetition structures (`for` loops, `while` loops, and nested loops).

---

## 1. `Marcelo_Jeepney.java` — Fix the Jeepney
Displays a jeepney route, minimum fare, and seating capacity using constants and variables.

**Sample Run:**
```text
Route: Matina-Roxas
Minimum Fare: P13
Seats: 22
```

---

## 2. `Marcelo_Allowance.java` — Weekly Allowance
Reads a student's name and weekly allowance to compute their daily school-day allowance.

**Sample Run:**
```text
Rafi
500
Name: Rafi
Weekly Allowance: P500.00
Daily Allowance: P100.00
```

---

## 3. `Marcelo_Change.java` — Canteen Change
Calculates the total purchase cost and customer change based on item price, quantity, and cash tendered.

**Sample Run:**
```text
45.00
2
100.00
Total: P90.00
Cash: P100.00
Change: P10.00
```

---

## 4. `Marcelo_PassFail.java` — If Pass or Fail
Uses an `if-else` condition to evaluate whether a student passed or failed based on a 75 passing grade.

**Sample Run:**
```text
Rafi
88
Name: Rafi
Grade: 88
Remarks: passed
```

---

## 5. `Marcelo_Discount.java` — Fare Discount
Uses `else-if` branching to apply a 20% fare discount for Students (`S`), Senior Citizens (`C`), and PWDs (`P`).

**Sample Run:**
```text
S
Passenger: Student
Fare: P10.40
```

---

## 6. `Marcelo_ReportCard.java` — Report Card Checker
Computes the average of four quarter grades and determines the DepEd descriptor, passing remarks, and academic honor distinction.

**Sample Run:**
```text
Rafi
95
96
97
96
Name: Rafi
Average: 96.00
Descriptor: Outstanding
Remarks: Passed
Honor: With High Honors
```

---

## 7. `Marcelo_LibraryFine.java` — Library Fine Checker
Calculates overdue library fines based on book category (`R`, `F`, or general) and checks if borrowing privileges are suspended.

**Sample Run:**
```text
Rafi
R
6
Borrower: Rafi
Days Overdue: 6
Fine: P120.00
Borrowing: Suspended
```

---

## 8. `Marcelo_MealOrder.java` — Canteen Meal Order
Uses a `switch` statement to process canteen meal selections, validate menu numbers, and compute the total order cost.

**Sample Run:**
```text
1
2
Meal: Chicken Adobo with Rice
Price: P65.00
Quantity: 2
Total: P130.00
```

---

## 9. `Marcelo_StepTracker.java` — Daily Step Tracker
Uses a `for` loop to track daily step counts, compute total and average steps, and count days reaching the 10,000-step goal.

**Sample Run:**
```text
3
12000
8500
10500
Day 1: 12000 steps
Day 2: 8500 steps
Day 3: 10500 steps
Total Steps: 31000
Average Steps: 10333.33
Days Goal Reached: 2
```

---

## 10. `Marcelo_TuronSales.java` — Turon Sales Tracker
Tracks daily turon pieces sold over multiple days, calculates total revenue and daily average, and counts sold-out days (120+ pieces).

**Sample Run:**
```text
3
130
90
120
Day 1: 130 pieces
Day 2: 90 pieces
Day 3: 120 pieces
Total Pieces: 340
Total Sales: P5100.00
Average per Day: 113.33
Sold-Out Days: 2
```

---

## 11. `Marcelo_SavingsGoal.java` — Savings Goal
Uses a `while` loop to calculate how many weeks of saving are required to afford an item and displays any leftover extra money.

**Sample Run:**
```text
Headphones
1000
350
Week 1:P350.00
Week 2:P700.00
Week 3:P1050.00
Item: Headphones
Weeks Needed: 3
Extra Money: P50.00
```

---

## 12. `Marcelo_EWallet.java` — E-Wallet Program
Implements an interactive menu-driven E-Wallet using a `while` loop and `switch` statement for cash-in, payments, balance inquiries, and exit.

**Sample Run:**
```text
500
1
200
2
150
4
Cash In: P200.00 | Balance: P700.00
Payment: P150.00 | Balance: P550.00
Thank you!
Final Balance: P550.00
```

---

## 13. `Marcelo_SeatPlan.java` — Classroom Seat Plan
Uses nested `for` loops and formatted printing (`%4d`) to generate a numbered classroom seating chart by rows and columns.

**Sample Run:**
```text
2
3
Row 1:
   1   2   3
Row 2:
   4   5   6
Total Seats: 6
```

---

## 14. `Marcelo_Condo.java` — Condo Unit Numbers
Uses nested `for` loops and `continue` to generate condo unit numbers across floors while skipping floor 13.

**Sample Run:**
```text
12
14
2
Floor 12: 1201 1202
Floor 14: 1401 1402
Total Units: 4
```

---

## 15. `Marcelo_Workout.java` — PE Workout Counter
Uses nested `for` loops to count repetitions across sets for a given exercise and calculates total repetitions performed.

**Sample Run:**
```text
Push-ups
3
4
Exercise: Push-ups
Set 1: 1 2 3 4
Set 2: 1 2 3 4
Set 3: 1 2 3 4
Total Reps: 12
```

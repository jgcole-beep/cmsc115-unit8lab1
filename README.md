# Lab Reflection: Git Version Control + Debugging (BuggyProgram)

## Student Name
Jelissa Coleman

## GitHub Repository URL
https://github.com/jgcole-beep/cmsc115-unit8lab1.git
---

# Commit 1: Initial Commit

## What did you include in this commit?
-The initial commit included: "Initial commit: BuggyProgram starter with JUnit tests"

## What was the purpose of this commit?
-The purpose of this commit was to represent the baseline version of this project.

---

# Commit 2: Task 1 (getGrade)

## Which tests in Task1Test were failing before your fix?
-testGrades() failed because getGrade(95) returned "Meets" instead of "Exceeds", and getGrade(85) returned "Exceeds" instead of "Meets".
- testEdges() failed because getGrade(80) returned "Does Not Meet" instead of "Meets".

## What was the issue in the code?
-The nested if/else statements had the "Meets" and "Exceeds" return values swapped, and using > instead of >= didn't include exact boundary scores like 80 in the "Meets" range.

## What change did you make to fix it?
-I swapped "Exceeds" and "Meets" so higher scores get "Exceeds" and middle scores get "Meets", and changed the comparisons from > to >= (score >= 90 and score >= 80).

## How did the tests help guide your fix?
-testGrades() showed that the top two grade labels were reversed, and testEdges() showed that cutoff values like 90 and 80 are supposed to be inclusive (>=) rather than strictly greater than (>).

---

# Commit 3: Task 2 (sumEvenNumbers)

## Which tests in Task2Test were failing before your fix?
-testSumEvenNumbers() failed with an ArrayIndexOutOfBoundsException (and even without that, it would be off by one because sum started at 1).
testOddNumbers() failed because it returned 1 instead of 0.
testEmpty() failed because it returned 1 instead of 0.

## What was the issue in the code?
-sum started at 1 instead of 0, the loop used i <= values.length instead of i < values.length (causing an out-of-bounds error), and the code indexed values[1] instead of values[i].

## What change did you make to fix it?
-I changed sum to start at 0, changed the loop condition to i < values.length, and used values[i] instead of values[1] for both the even check and adding to sum.

## How did the tests help guide your fix?
-testSumEvenNumbers() showed the loop was going out of bounds and needed to sum 2 + 4 + 6 = 12, while testOddNumbers() and testEmpty() showed that an empty or all-odd array should return 0 instead of 1.

---

# Commit 4: Task 3 (sumRange)

## Which tests in Task3Test were failing before your fix?
-testSumRangeReverseOrder() failed because sumRange(5, 1) returned 0 instead of 15.
testSumRangeNormalOrder() and testSumRangeSingleValue() already passed.

## What was the issue in the code?
-The for loop assumed start was always less than or equal to end (for (int i = start; i <= end; i++)), so when start was greater than end, the loop condition was immediately false and returned 0.

## What change did you make to fix it?
-I set the lower bound to the smaller value between start and end and the upper bound to the larger value (or swapped them when start > end) before running the loop from low to high.

## How did the tests help guide your fix?
-testSumRangeReverseOrder() showed that passing a larger start value than end value should still add all numbers in that range (5 + 4 + 3 + 2 + 1 = 15), while testSumRangeNormalOrder() and testSumRangeSingleValue() confirmed normal and single-number ranges still worked.

---

# Overall Reflection

## Which task was the easiest to fix? Why?
-Task 1 (getGrade) was the easiest to fix because it only involved nested if/else statements and boundary checks. Once I saw which grade labels were swapped and where >= was needed instead of >, the fix was straightforward.

## Which task was the most difficult? Why?
-Task 2 (sumEvenNumbers) had the most bugs to catch at once—the accumulator started at 1 instead of 0, the loop used <= instead of < (causing an out-of-bounds error), and the code accessed values[1] instead of values[i]. Task 3 also required thinking through how to handle reversed bounds when start is greater than end.

## How did Git help you track your progress through the debugging process?
-Git let me separate each fix into its own commit with a clear message so I could see what changed at each step and keep my repository organized as I finished each task.

## Why is it important to make small, frequent commits when debugging code?
-Small, frequent commits keep changes focused on one issue at a time, make it easier to see what broke or fixed something, and let you roll back a single change without losing unrelated work.

## What did you learn about using JUnit tests to guide debugging?
-JUnit tests point directly to what behavior is expected and show which exact cases fail before a fix. Checking normal cases, edge/boundary cases, and special inputs like empty arrays or reversed ranges helps make sure a fix actually covers everything.

---

# Commit 5: Final Reflection

## What did you complete or update before making this final commit?
-I finished fixing all three methods in BuggyProgram (getGrade, sumEvenNumbers, and sumRange), verified the JUnit tests for each task, filled out the commit reflections and Overall Reflection in README.md, and double-checked my name, repository URL, and commit history.

## Why is it useful to document your work after completing a programming task?
-Documenting your work helps you remember why you made specific choices later, makes it easier for someone else (or a grader) to follow your thought process, and builds good habits for real-world projects.

# Day 8 test: Shaik Aahil Farhan

## Q1
Prediction: true`, `false`, `true`.
Reason: == checks if the reference point to the same object, s1 and s2 share the same string literal object but new for s3 creates a new object

Actual output:
```
true
false
true
```
Right because output matches and prediction

## Q2
Prediction: 3.0
Reason: both total and count are integers so it does integer division and ignores the
fractional part, casting into double fixes it  "double average = (double) total / count;"

Actual Output:
```
3.0
```
Right because output matches and prediction

## Q3
Prediction: 500 500
Reason: x and y refer to the same account object so changing y.balance will change x.balance
Actual Output:
```
500
500
```
Right because output matches and prediction

## Q4
Prediction: A then C finally 1
Reason: try blocks first prints A and returns 1, before actually returning it prints final block content and then prints the return content
Actual Output:
```
A
C
1
```
Right because output matches and prediction

## Q5
Prediction: L2 start L3 start Caught in main Done
Reason:l2 start will be printed then l3 start then the divide by zero exception the exception will loop back and caught in main will be executed finally "done"
Actual Output:
```
L2 start
L3 start
Caught in main
Done
```
Right because output matches and prediction


## Q6
a. Checked: the booking server might temporarily fail, so the caller can handle the failure or retry.

b. Unchecked: a null passenger is mostly a programming error.

c. Checked: a full train is an expected booking outcome that the caller can handle and explain to the user.

d. Unchecked: reading outside the array is a programming error.

## Q7
Prediction: Doesnt Compile
Code will not compile because a.fetech() fails as a is an object of Animal and it doesnt has any fetch method, If that line is removed, a.sound() prints Woof.

To call fetch() safely, we should check whether a refers to a Dog, then only we can call the method:

Actual Output:
```
Woof
```
Right matches with the terminal 

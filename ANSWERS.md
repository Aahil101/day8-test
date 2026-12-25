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

## A1
Why can’t we multiply all 350 units by Rs 4.50?

ANS: The units are charged at different rates depending on their slab, so multiplying all 350 by Rs 4.50 would overcharge the first 200 units.

How does the code avoid charging the same unit twice?

ANS: Each condition calculates only the units in the current slab and adds the charges from earlier slabs once.

Output:
```
80 units -> Rs 0.0
150 units -> Rs 112.5
350 units -> Rs 900.0
500 units -> Rs 1725.0
-20 units -> Invalid reading
```

## A2
## A2
Why might a classmate’s program print Average: 66.00?
They may have divided two integers first, which gives 66 then stored that result as a double. Casting one value to double before dividing keeps the fractional part.

Does the second-highest logic work for {91, 91, 60}?
Yes. I treat second-highest as the second distinct value, so the answer is 60.

Why does the reverse loop stop at the middle?
Each swap puts two values in their reversed positions. After reaching the middle, the array is fully reversed; continuing would swap those pairs back.

## Part 3 

Why does Customer have no setter for phone?
Changing a phone number after booking could make the booking record point to the wrong customer details.

Why does ticketsFor count Asha’s two tickets when they use different Customer objects?
It uses equals(), which compares customers by phone number. Using == would compare object identity and wouldn’t count the different object.

Why should equals() and hashCode() be overridden together?
HashSet uses hashCode() to find a bucket and equals() to check for a match. Equal customers need matching hash codes to behave correctly in a HashSet.

Why is Ticket abstract?
A generic Ticket has no specific type or price. The subclasses provide those details.

Why is SeatAlreadyBookedException checked while InvalidSeatException is unchecked?
A taken seat is a booking outcome the caller can handle. An invalid seat number programming error.

If regular tickets rise to Rs 180, how many classes need changes?
Change RegularTicket’s price. StudentTicket calls super.price(), so its discounted price updates automatically.

## PART 4

Why did we use a branch instead of working directly on main?
A branch lets a team develop and review changes separately while keeping main stable.

How many commits are on my branch, and which are also on main?
My branch has 6 commits

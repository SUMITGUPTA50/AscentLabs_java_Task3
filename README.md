# AscentLabs_Java_Task3

A console-based Campus Club Manager written in Java using Object-Oriented Programming for Task 3 of my Ascent Labs Java Internship.

## What it does
- Models a `Member` base class extended by `President`, `Treasurer`, and `Volunteer` subclasses stored in an `ArrayList<Member>`.
- Uses method overriding (`roleTitle()`, `workDetails()`, `allowFund()`) to display role-specific responsibilities and fund approval permissions without `instanceof` checks.
- Supports viewing all members, adding new members with duplicate ID prevention, removing members by ID, and checking fund approval access.

## How to run
1. Clone this repository:

git clone [https://github.com/SUMITGUPTA50/AscentLabs_Java_Task3.git](https://github.com/SUMITGUPTA50/AscentLabs_Java_Task3.git)
cd AscentLabs_Java_Task3

##output

--- Campus Club Manager ---
1. Show all members summary
2. Add new member
3. Delete member by ID
4. Check fund approval access
5. Quit app
Enter your choise: 1

--- Current Club Members ---
ID: 101 | Name: Sumit | Role: President | Duties: Handles overall club decisions (Batch 2026) | Fund Access: YES
ID: 102 | Name: Rohan | Role: Treasurer | Duties: Manages bills & cash in hand (Rs 5000.00) | Fund Access: YES
ID: 103 | Name: Priya | Role: Volunteer | Duties: Ground work in Tech Wing | Fund Access: NO

Enter your choise: 4
Enter Member ID to check fund access: 103
Priya (Volunteer) is NOT allowed to approve club funds.

Enter your choise: 5
Closing Campus Club Manager!

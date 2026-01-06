===== Smart Expense Splitter =====
1. Add User
2. Create Group
3. Add Expense
4. View Balances
5. Exit
Enter your choice:
1️⃣ ADD USER (3 users add karte hain)
🧑 User 1
INPUT


Enter name: Aman
Enter email: aman@gmail.com
OUTPUT

sql
Copy code
✅ User added successfully with ID: 1
📦 DB (users table)


1 | Aman | aman@gmail.com
🧑 User 2
INPUT


1
Enter name: Rahul
Enter email: rahul@gmail.com
OUTPUT

sql
Copy code
✅ User added successfully with ID: 2
🧑 User 3
INPUT


1
Enter name: Neha
Enter email: neha@gmail.com
OUTPUT

sql
Copy code
✅ User added successfully with ID: 3
2️⃣ CREATE GROUP
🧩 Group create
INPUT

2
Enter group name: Goa Trip
OUTPUT

sql
Copy code
✅ Group created with ID: 1
Add members (comma separated user IDs):
👥 Add members
INPUT


1,2,3
OUTPUT

sql
Copy code
Member IDs: [1, 2, 3]
✅ Member added to group: userId=1
✅ Member added to group: userId=2
✅ Member added to group: userId=3
📦 DB

groups


1 | Goa Trip
group_members

Copy code
1 | 1
1 | 2
1 | 3
3️⃣ ADD EXPENSE
💰 Expense details
INPUT


3
Enter Group ID: 1
Enter Paid By User ID: 1
Enter amount: 900
Enter description: Hotel Bill
Enter member IDs (comma separated) for splitting:
INPUT

Copy code
1,2,3
OUTPUT

Generated expenseId: 1
✅ Transaction added: from=2 to=1
✅ Transaction added: from=3 to=1
✅ Expense added & split successfully
📦 DB

expenses

Copy code
1 | 1 | 1 | 900 | Hotel Bill
transactions

Copy code
1 | 2 | 1 | 300 | 1
2 | 3 | 1 | 300 | 1
4️⃣ VIEW BALANCES
INPUT

Copy code
4
OUTPUT

diff
Copy code
===== Current Balances =====
Rahul owes Aman ₹300.0
Neha owes Aman ₹300.0
5️⃣ EXIT
INPUT

Copy code
5
OUTPUT
👋 Thank you for using Smart Expense Splitter!





✅ FINAL DATABASE STATE


SELECT * FROM users;
SELECT * FROM groups_;
SELECT * FROM group_members;
SELECT * FROM expenses;
SELECT * FROM transactions;


powershell
Copy code
👋 Thank you for using Smart Expense Splitter!

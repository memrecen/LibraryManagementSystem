📚 Library Management System
-------------------------------------------------------------------------------------

This project is a comprehensive library management automation developed using NetBeans IDE as part of the Visual Programming course. Built with the Java Swing library to provide a rich user interface, the application utilizes an SQLite database for backend data management.

-------------------------------------------------------------------------------------
🛠️ Technical Specifications

- Development Environment: NetBeans IDE.

- Programming Language: Java.

- Architecture: Model-View-Controller (MVC).

- Database: SQLite (via JDBC Driver).

-------------------------------------------------------------------------------------

🚀 Core Features
-------------------------------------------------------------------------------------
🔐 Security and Authentication
* Admin Registration: A secure registration system for new administrators featuring National ID (TC) and email validation.

* Login Panel: Secure access control via authorized username and password.

* Profile Management: Features to update user information, change passwords, and delete accounts.

-------------------------------------------------------------------------------------

📖 Book Management
* Inventory Control: Detailed book entry including Title, Author, Release Year, Genre, Number of Pages, Stock, and Preface.

* Advanced Search: Dynamic search by Book ID, title, or author, with filtering by stock status.

* Editing & Information: Tools to update existing book records and view which members have currently rented a specific book.

-------------------------------------------------------------------------------------

👥 Member Operations
* Member Registration: Detailed registration for members including educational status, gender, and contact information.

* Penalty System: Automated tracking and payment module for fines calculated on overdue returns.

* Member Status: Real-time tracking of books currently held by a member and their respective due dates.

-------------------------------------------------------------------------------------

🔄 Lending & Returns
* Lending: A lending process that checks member debt status and book availability before processing.

* Automated Date Calculation: Flexible return periods and grace days calculated based on the book's page count.

* Return Process: Simple one-click book return with automated return date logging.

-------------------------------------------------------------------------------------

📊 Statistics and Analysis
* Comprehensive Reporting: Detailed listing of all rental history.

* Top Performers: Identification of the most active members and the most popular books.

* Educational Filtering: Analysis of reading habits categorized by education levels (Secondary School, High School, University, etc.).

-------------------------------------------------------------------------------------

📦 Installation and Setup
1. Open NetBeans IDE.

2. Import the project (Import Project).

3. Ensure the sqlite-jdbc-3.20.1.jar file is added to the project Libraries.

4. Right-click Main.java and select Run to launch the application.

-------------------------------------------------------------------------------------

Developed by Muhammed Emre Cengiz (mec)



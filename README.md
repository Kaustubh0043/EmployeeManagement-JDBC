# Employee Management JDBC Project

This is a simple **Employee Management System** built in **Java** using **JDBC** and **MySQL**.
It allows you to **add, view, and delete employees** from a MySQL database.

---

## Project Structure

```
jdbc/
├── src/
│   └── EmployeeManagement.java       # Java source code
├── lib/
│   └── mysql-connector-j-9.4.0.jar  # MySQL JDBC connector
├── create_db.sql                     # SQL script to create database and table
└── .gitignore                        # ignores bin folder
```

---

## Prerequisites

1. **Java JDK** installed on your system
2. **MySQL server** running locally
3. **MySQL Workbench** or any MySQL client (optional)
4. The JDBC connector is included in `lib/`

---

## Database Setup

You can create the database and table using the included `create_db.sql` file:

1. Open **MySQL Workbench**
2. Open `create_db.sql`
3. Execute the script to create the database `jdbc` and table `employees`

---

## How to Compile & Run

1. Open **Command Prompt** and navigate to the project folder:

```cmd
cd "C:\Users\kaust\OneDrive\Documents\jdbc"
```

2. Compile the Java program:

```cmd
javac -cp "lib\mysql-connector-j-9.4.0.jar" src\EmployeeManagement.java -d bin
```

3. Run the program:

```cmd
java -cp "bin;lib\mysql-connector-j-9.4.0.jar" EmployeeManagement
```

4. Follow the console menu to **Add**, **View**, or **Delete** employees.

---

## Notes

* Make sure to update the **username** and **password** in `EmployeeManagement.java` to match your MySQL credentials:

```java
String user = "root";       // your MySQL username
String pass = "password";   // your MySQL password
```

* The `bin/` folder is ignored in GitHub via `.gitignore`

---

## License

This project is open-source and free to use.

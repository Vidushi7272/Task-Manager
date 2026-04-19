# 📝 Task Manager (Java + JDBC)

A console-based Task Manager application built using **Java and MySQL (JDBC)**.
This project focuses on task organization using **priority-based ordering** and dynamic sorting.

---
## 📌 Overview

A CLI-based Task Manager built using Java and JDBC that allows users to manage tasks efficiently with dynamic priority reordering.

💡 Key Highlight:
Implements a custom priority system where tasks are reordered in real-time using a position-based algorithm, ensuring no duplicate priorities and consistent ordering.
## 🎥 Sample Output

[ ] 1 | 101 | 2026-04-20 | Study DSA
desc: Practice arrays

[✔] 2 | 102 | 2026-04-21 | Complete project
desc: Task Manager

## 🚀 Features

* Add tasks with title, description, and due date
* Mark tasks as completed
* Delete tasks
* Sort tasks by:

  * Creation order (ID)
  * Due date
  * Priority
* Assign priority dynamically (reorders tasks)
* Persistent sorting behavior during runtime
* Reset entire task list (fresh start)

---

## 🧠 Core Logic & Working

### 🔹 1. Priority-based Reordering

The project uses a **`position` column** to manage task priority.

* When a task is assigned a priority:

  * Existing tasks with equal or lower priority are shifted down
  * The selected task is placed at the desired position

👉 This ensures:

* No duplicate positions
* Proper ordering of tasks

⚠️ Note:
If **no priority is assigned**, sorting by priority will simply reflect the **default order (based on insertion)**.

---

### 🔹 2. Smart Display System

You **do NOT need to manually view the table again and again**.

✔ After every user action:

* The updated task list is automatically displayed

✔ The program remembers your last sorting choice:

* If you selected sorting by priority → it will continue showing priority order
* This continues until:

  * You change sorting
  * OR restart the program

---

### 🔹 3. Sorting Behavior on Restart

* During execution → last selected sorting is preserved
* After restarting the program → default sorting is applied:

👉 **Sorting resets to ID (creation order)**

---

### 🔹 4. Auto-Increment Behavior (Important Insight)

The `id` column uses **AUTO_INCREMENT**.

👉 This means:

* Even if you delete all tasks
* The next task will NOT start from 1

Example:

```
Deleted all tasks → next ID might be 15
```

---

### 🔹 5. Reset List (Option 8)

To solve the above issue, an option is provided:

👉 **Option 8: Restart your list**

This will:

* Truncate the table
* Reset ID back to 1
* Start fresh (like a new day)

💡 Think of it as:

> Ending your day and starting with a clean slate

---

## 🗄 Database Schema

```sql
CREATE TABLE tasks (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    description TEXT,
    status TINYINT(1) DEFAULT 0,
    due_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    position INT
);
```

---

## ⚙️ Setup Instructions

1. Clone the repository
2. Create a MySQL database named `taskdb`
3. Create the `tasks` table using the schema above
4. Create a file named `db.properties` in project root:

```
url=jdbc:mysql://localhost:3306/taskdb
user=root
password=yourpassword
```

5. Run the project

---

## 🔐 Security Note

* `db.properties` is not included in the repository
* Use `db.example.properties` as a reference

---

## 📌 Future Improvements

* GUI (JavaFX / Swing)
* REST API (Spring Boot)
* User authentication
* Task categories/tags
* Notifications/reminders

---

## 💡 Key Learning Outcomes

* JDBC integration with MySQL
* Priority-based data reordering
* Dynamic sorting logic
* Clean separation of logic and configuration
* Real-world handling of auto-increment behavior

---

## 🎯 Summary

This project is not just CRUD — it demonstrates:

* Thoughtful data handling
* Priority-based task management
* User-friendly runtime behavior

---

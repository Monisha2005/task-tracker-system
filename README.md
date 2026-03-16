# 📝 Task Tracker System

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)
![JDBC](https://img.shields.io/badge/JDBC-Database-green?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen?style=for-the-badge)

A console-based **Task Tracker System** similar to JIRA built with **Core Java**, **JDBC**, and **MySQL**.

---

## ✨ Features

| Feature | Description |
|---|---|
| 📁 Create Project | Add new projects with name and description |
| 👤 Add User | Register team members with email |
| 📌 Add Task | Create tasks with priority under a project |
| 🔄 Update Status | Move tasks: To Do → In Progress → Done |
| 📅 Due Date | Set and validate due dates |
| ⚠️ Overdue Alert | Automatically detect tasks past due date |
| 📋 View Tasks | View all tasks sorted by due date |
| 🗑️ Delete Task | Remove completed or cancelled tasks |

---

## 🛠️ Tech Stack

- **Language:** Java 17
- **Database:** MySQL 8.0
- **Connectivity:** JDBC
- **IDE:** IntelliJ IDEA
- **Architecture:** Layered (Model → Service → DAO → Utility)

---

## 📁 Project Structure

```
TaskTrackerSystem/
├── src/
│   ├── model/
│   │   ├── Project.java
│   │   ├── Task.java             # Implements Comparable
│   │   ├── User.java
│   │   ├── TaskStatus.java       # Enum: TODO, IN_PROGRESS, DONE
│   │   └── Priority.java         # Enum: LOW, MEDIUM, HIGH
│   ├── service/
│   │   ├── TaskService.java      # Interface
│   │   └── TaskServiceImpl.java  # Business logic
│   ├── dao/
│   │   ├── ProjectDAO.java
│   │   └── TaskDAO.java
│   ├── exception/
│   │   ├── ProjectNotFoundException.java
│   │   ├── TaskNotFoundException.java
│   │   └── InvalidStatusException.java
│   ├── util/
│   │   ├── DBConnection.java
│   │   ├── DateUtil.java
│   │   ├── FileHandler.java
│   │   └── InputValidator.java
│   └── Main.java
└── lib/
    └── mysql-connector-java.jar
```

---

## 🗄️ Database Setup

```sql
CREATE DATABASE task_tracker_db;
USE task_tracker_db;

CREATE TABLE users (
    user_id   VARCHAR(10) PRIMARY KEY,
    user_name VARCHAR(100) NOT NULL,
    email     VARCHAR(100) NOT NULL
);

CREATE TABLE projects (
    project_id   VARCHAR(10) PRIMARY KEY,
    project_name VARCHAR(100) NOT NULL,
    description  VARCHAR(255),
    created_date VARCHAR(20) NOT NULL
);

CREATE TABLE tasks (
    task_id      VARCHAR(10) PRIMARY KEY,
    title        VARCHAR(100) NOT NULL,
    description  VARCHAR(255),
    status       VARCHAR(20) NOT NULL DEFAULT 'TODO',
    priority     VARCHAR(10) NOT NULL DEFAULT 'MEDIUM',
    assigned_to  VARCHAR(10),
    project_id   VARCHAR(10) NOT NULL,
    due_date     VARCHAR(20),
    created_date VARCHAR(20) NOT NULL,
    FOREIGN KEY (project_id) REFERENCES projects(project_id),
    FOREIGN KEY (assigned_to) REFERENCES users(user_id)
);
```

Update `DBConnection.java` with your MySQL password.

---

## ▶️ How to Run

1. Open project in IntelliJ IDEA
2. Add `mysql-connector-java.jar` to libraries
3. Run the SQL script in MySQL Workbench
4. Open `Main.java` → Click ▶️ Run

### Correct Usage Order:
```
1️⃣ Create Project   → Option 1
2️⃣ Add Users        → Option 3
3️⃣ Add Tasks        → Option 5
4️⃣ Update Status    → Option 6
5️⃣ View Overdue     → Option 8
```

---

## 💻 Sample Output

```
===== 📝 TASK TRACKER SYSTEM =====
Choose option: 1
Project Name: Java Learning Journey
✅ Project created! ID: PRJ101

Choose option: 7
📋 TASKS FOR: Java Learning Journey
  [TSK1001] Build Bank Management System
      Status   : 📋 To Do
      Priority : 🔴 High
      Due Date : 2026-06-30
```

---

## 🆕 New Concepts Learned

| Concept | How I Used It |
|---|---|
| **Enum** | TaskStatus and Priority constants |
| **Comparable** | Sort tasks by due date |
| **Stream API** | Filter overdue tasks |
| **LocalDate** | Date validation and comparison |
| **Foreign Keys** | 3-table relational DB |
| **Method References** | Task::isOverdue, System.out::println |

---

## 📚 What I Learned

- ✅ Enum for type-safe constant values
- ✅ Comparable interface for natural ordering
- ✅ Java Stream API — filter(), peek(), count()
- ✅ Method references with ::
- ✅ LocalDate for date operations
- ✅ Multi-table relational database design
- ✅ Foreign Key constraints for data integrity

---

## 🔜 Future Enhancements

- [ ] Convert to Spring Boot REST API
- [ ] Add Spring Security with JWT
- [ ] Build React frontend dashboard
- [ ] Add email notifications for overdue tasks
- [ ] Deploy on AWS

---

## 👩‍💻 Author

**Monisha**
- 🎓 2026 Fresher | Java Developer
- 💼 [LinkedIn](https://linkedin.com/in/YOUR_PROFILE)
- 🐙 [GitHub](https://github.com/Monisha2005)

---

⭐ If you found this helpful, please give it a star!

> *"Project 2 of my Java journey — mastered Enum, Stream API, Comparable, and relational database design."*
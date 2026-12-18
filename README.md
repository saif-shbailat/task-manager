# Task Management System 

A Java-based application designed to organize, prioritize, and track daily tasks efficiently. Users can add new tasks, set priority levels, and automatically move completed tasks to a dedicated "Completed Tasks" list. Built using Object-Oriented Programming (OOP) principles.

---

## Features  

- User Authentication: Secure login system (Loginclass) to access and manage personal task boards.

- Add & Track Tasks: Easily create and add new tasks to your active task list (TaskManager).

- Completed Tasks Workflow: Mark tasks as finished to automatically move them from the active list to the completed tasks list.

- Priority Levels: Categorize urgent tasks using high-priority classification (HighpriorityTask).

- Structured Task Board: View and organize both active and completed tasks cleanly using a structured board (TaskBordclass).


---

## Project Structure

- Loginclass.java – Handles user login and access control.

- Task.java – Base class representing a general task and its attributes.

- HighpriorityTask.java – Subclass extending Task for urgent/high-priority items.

- TaskBordclass.java – Manages the display and organization of active and completed task boards.

- TaskManager.java – Core logic for adding tasks, updating statuses, and moving finished tasks to the completed list.


---

## Technologies Used 

- Language: Java (JDK)
- IDE: Eclipse
- Concepts: Object-Oriented Programming (Inheritance, Encapsulation, Polymorphism)


---

## How to Run 

- Clone or download this repository to your computer.
- Open the project in Eclipse (or any Java IDE like IntelliJ / NetBeans).
- Locate the main class containing the main method inside src/Mc1/.
- Run the project and follow the on-screen instructions to log in, add tasks, and mark them as completed.

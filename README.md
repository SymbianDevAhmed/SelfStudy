# 📚 Java Collections Self Study

<p align="center">
  A Java console exercise that uses a student list to demonstrate sets, maps, linked lists, and iterators.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-26-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 26"/>
  <img src="https://img.shields.io/badge/Ant-C71A36?style=for-the-badge" alt="Ant"/>
  <img src="https://img.shields.io/badge/Console-Java_Application-3776AB?style=for-the-badge" alt="Console Java_Application"/>
</p>

---

## 📌 About the Project

The project explores different collection types and demonstrates how they can be used to store, manage, access, and modify groups of objects.

The main topics covered are:

- Sets
- LinkedList
- HashSet
- HashMap
- Iterators

---

## ✨ Key Features

- 📋 Add and search for students by name.
- ⚙️ Display IDs and names in three collection types.
- 📊 Remove a name directly or through an iterator.

---

## 🚀 First demo

Open [`SelfStudy.java`](src/selfstudy/SelfStudy.java) to follow the numbered menu branches. The NetBeans project targets JDK 26.

| Menu option | Collection in action |
|---|---|
| 1 — Add Student | `HashSet` checks name uniqueness, `HashMap` maps the ID to the name, and `LinkedList` preserves insertion order. |
| 2 — Remove Student | Removes the name and its associated entries. |
| 3 — Search Student | `HashSet.contains()` checks for the name. |
| 4 — Display Students | Prints all three representations. |
| 5 — Remove Student Using Iterator | Removes a matching entry with `Iterator.remove()` and updates the set and map. |
| 6 — Exit | Closes the application. |

Try adding ID `101` with the name `Ahmed`, displaying the collections, then removing `Ahmed` with option 5. Records are kept in memory during the run. Reusing an ID with another name replaces its map entry.

---

## 🧠 Java Concepts Applied

A `HashSet` tracks unique names, a `HashMap` maps IDs to names, and a `LinkedList` stores insertion order. An `Iterator` traverses the list and removes a matching name.

---

## 🛠️ Technologies & Tools

<p align="center">
  <img src="https://img.shields.io/badge/Ant-1B6AC6?style=for-the-badge" alt="Ant"/>
  <img src="https://img.shields.io/badge/GitHub-Repository-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub Repository"/>
</p>

The checked-in NetBeans project uses Ant.

---

## 📂 Project Structure

```text
SelfStudy/
├── src/selfstudy/
│   └── SelfStudy.java
├── build.xml
└── README.md
```

---

## ▶️ How to Run

### Prerequisites

- JDK 26
- Apache NetBeans

### Run in NetBeans

1. Clone or download the repository and open the project root in NetBeans.
2. Select JDK 26 as the project platform and choose **Run Project**.
3. Follow the menu walkthrough above. With Ant and JDK 26 installed, you can also run `ant run` from the project root.

---

## 🎯 Learning Objectives

- Compare how collection types represent the same data and practise safe iterator removal.

---

## 👨‍💻 Developer

**[Ahmed Gaber](https://github.com/SymbianDevAhmed)**

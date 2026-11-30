# 📚 Java Collections Framework - Self Study

> A Java self-study project focused on understanding and practicing the fundamental concepts of the **Java Collections Framework**.

---

## 🧪 Explore the examples by menu option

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

## 📌 Project Overview

The project explores different collection types and demonstrates how they can be used to store, manage, access, and modify groups of objects.

The main topics covered are:

- Sets
- LinkedList
- HashSet
- HashMap
- Iterators

---

## 🧩 Topics Covered

### 🔹 **`Sets`**

A collection that does not allow duplicate elements.

The examples cover:

- Adding elements using `add()`
- Removing elements using `remove()`
- Checking whether an element exists using `contains()`

---

### 🔗 **`LinkedList`**

A doubly-linked list that allows elements to be inserted and removed dynamically.

The examples cover:

- Adding elements using `add()`
- Adding elements at the beginning using `addFirst()`
- Adding elements at the end using `addLast()`
- Removing elements using `remove()`
- Removing the first element using `removeFirst()`
- Removing the last element using `removeLast()`

---

### 🔸 **`HashSet`**

A `Set` implementation backed by a `HashMap`.

The examples cover:

- Adding elements
- Removing elements
- Checking the collection size

---

### 🗺️ **`HashMap`**

A `Map` implementation based on a hash table.

The examples cover:

- Adding key-value pairs using `put()`
- Removing entries using `remove()`
- Working with key-value pairs

---

### 🔄 **`Iterators`**

An `Iterator` allows traversal through the elements of a collection.

The examples cover:

- Traversing collection elements using `hasNext()` and `next()`
- Removing elements safely while iterating using `iterator.remove()`

---

## 🧠 Key Concepts

- Java Collections Framework
- Lists
- Sets
- Maps
- LinkedList
- HashSet
- HashMap
- Iterators
- Adding and removing elements
- Traversing collections

---

## 🛠️ Technologies Used

<div align="center">

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Java Collections](https://img.shields.io/badge/Java%20Collections-5382A1?style=for-the-badge&logo=openjdk&logoColor=white)
![NetBeans](https://img.shields.io/badge/NetBeans-1B6AC6?style=for-the-badge&logo=apache-netbeans-ide&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)

</div>

---

## 📂 Project Structure

```text
SelfStudy/
├── src/
│   └── selfstudy/
│       └── SelfStudy.java
├── nbproject/
├── build.xml
├── manifest.mf
├── README.md
└── .gitignore
```

---

## ▶️ How to Run

1. Clone or download the repository.
2. Open the project in NetBeans.
3. Open `SelfStudy.java`.
4. Run the Java application.
5. Review the collection examples and their output in the console.

---

## 📖 Learning Reference

This project is based on self-study material covering the Java Collections Framework, including Sets, LinkedList, HashSet, HashMap, and Iterators.

The material also summarizes when to use each collection type:

- **`HashSet`**: Fast operations and unordered data.
- **`HashMap`**: Key-value pairs.
- **`LinkedList`**: Frequent insertions and deletions.
- **`Iterators`**: Traversing and modifying collections.

---

## 🎯 Learning Objective

The purpose of this project is to strengthen practical understanding of Java Collections and how different collection types can be used to manage groups of objects.

---

## 👨‍💻 Developer

**[Ahmed Gaber](https://github.com/SymbianDevAhmed)**

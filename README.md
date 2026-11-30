
# 📚 Java Collections Framework – Self Study

<p align="center">
  A Java application demonstrating collection management, data structure integration, and iterator-based operations through an interactive student management scenario.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-26-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 26"/>
  <img src="https://img.shields.io/badge/Apache_Ant-Build_Tool-A81C7D?style=for-the-badge&logo=apacheant&logoColor=white" alt="Apache Ant"/>
  <img src="https://img.shields.io/badge/Java-Collections_Framework-3776AB?style=for-the-badge" alt="Java Collections"/>
  <img src="https://img.shields.io/badge/Interface-Console-1F4E78?style=for-the-badge" alt="Console"/>
</p>

---

## 📌 About the Project

The **Java Collections Framework – Self Study** project is a Java application developed to practise fundamental collection concepts, data structure operations, and iterator-based element management through a practical student management scenario.

The application integrates three different Java collection implementations to manage student names, student IDs, and ordered student records.

Each collection serves a specific purpose:

- `HashSet` maintains unique student names.
- `HashMap` associates student IDs with their corresponding names.
- `LinkedList` maintains an ordered collection of student names.

The application demonstrates how multiple data structures can work together within a single interactive console application.

---

## ✨ Key Features

- 👤 **Student Registration** — Add students using an ID and name.
- 🧩 **Duplicate Name Prevention** — Prevent duplicate student names using `HashSet`.
- 🗺️ **Key-Value Mapping** — Associate student IDs with names using `HashMap`.
- 📋 **Ordered Student Records** — Maintain student names in insertion order using `LinkedList`.
- 🔍 **Student Searching** — Check whether a student exists using `contains()`.
- 🗑️ **Student Removal** — Remove student information from the associated collections.
- 🔄 **Iterator-Based Removal** — Remove elements safely from a linked list during iteration.
- 🔗 **Collection Coordination** — Demonstrate coordinated operations across multiple data structures.
- 📊 **Collection Display** — Display student information as stored in each collection.
- 💻 **Interactive Console Menu** — Access student management operations through a menu-driven interface.

---

## 🧠 Java Concepts Applied

| Concept | Description |
|---|---|
| **Java Collections Framework** | Use standard Java collection implementations to manage student data. |
| **Set-Based Collections** | Maintain unique student names using `HashSet`. |
| **Map-Based Collections** | Associate student IDs with names using `HashMap`. |
| **List-Based Collections** | Maintain ordered student names using `LinkedList`. |
| **Generics** | Define collection element and key-value types using `String` and `Integer`. |
| **Iterators** | Traverse collection elements using `hasNext()` and `next()`. |
| **Safe Element Removal** | Remove linked list elements during iteration using `Iterator.remove()`. |
| **Autoboxing and Unboxing** | Work with primitive student IDs and their `Integer` wrapper representation. |
| **Conditional Statements** | Validate student existence and determine operation outcomes. |
| **Switch Expressions and Rules** | Handle menu selections using arrow-style switch rules. |
| **Loops** | Process menu operations and traverse collections. |
| **Input Handling** | Accept user input using the `Scanner` class. |

---

## 🛠️ Technologies & Tools

<p align="center">
  <img src="https://img.shields.io/badge/Apache_NetBeans-IDE-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white" alt="Apache NetBeans"/>
  <img src="https://img.shields.io/badge/Java-Data_Structures-5382A1?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java Data Structures"/>
  <img src="https://img.shields.io/badge/Git-Version_Control-F05032?style=for-the-badge&logo=git&logoColor=white" alt="Git"/>
  <img src="https://img.shields.io/badge/GitHub-Repository-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/>
</p>

The project uses Java 26, Apache Ant, and the standard Java Collections Framework.

The application uses the following Java classes and interfaces:

- `HashSet`
- `HashMap`
- `LinkedList`
- `Iterator`
- `Scanner`

No external application dependencies or database configuration are required.

---

## 📂 Project Structure

```text
SelfStudy/
├── nbproject/
│   ├── build-impl.xml
│   ├── genfiles.properties
│   ├── project.properties
│   └── project.xml
├── src/
│   └── selfstudy/
│       └── SelfStudy.java
├── .gitignore
├── build.xml
├── manifest.mf
└── README.md
```

### File Responsibilities

| File | Responsibility |
|---|---|
| [`SelfStudy.java`](src/selfstudy/SelfStudy.java) | Application entry point containing collection management, student operations, and the interactive console menu. |
| [`build.xml`](build.xml) | Apache Ant build configuration. |
| [`nbproject/project.properties`](nbproject/project.properties) | Java compiler settings and NetBeans project configuration. |
| `manifest.mf` | Application manifest configuration. |
| `.gitignore` | Defines files and directories excluded from version control. |
| `README.md` | Provides project documentation and execution instructions. |

---

## 🔗 System Architecture

```mermaid
graph TD
    A["Student Management Application"] --> B["HashSet"]
    A --> C["HashMap"]
    A --> D["LinkedList"]
    B --> E["Unique Student Names"]
    C --> F["Student ID and Name Mapping"]
    D --> G["Ordered Student Names"]
    D --> H["Iterator"]
    H --> I["Safe Element Removal"]
```

The application combines three complementary data structures to demonstrate different approaches to storing and managing student information.

All application operations are currently coordinated within the `main()` method of the `SelfStudy` class.

### Collection Initialisation

```java
HashSet<String> students = new HashSet<>();

HashMap<Integer, String> studentMap = new HashMap<>();

LinkedList<String> studentList = new LinkedList<>();
```

### Collection Responsibilities

| Collection | Stored Data | Primary Responsibility |
|---|---|---|
| `HashSet<String>` | Student names | Duplicate prevention and existence checks. |
| `HashMap<Integer, String>` | Student IDs and names | Key-value association. |
| `LinkedList<String>` | Student names | Ordered storage and iteration. |
| `Iterator<String>` | Linked list traversal | Safe element removal during iteration. |

---

## 📚 Data Structures Demonstrated

### 1. HashSet

`HashSet` is a set implementation that stores unique elements without guaranteeing their iteration order.

In this project, it is used to prevent duplicate student names and provide efficient existence checks.

```java
HashSet<String> students = new HashSet<>();
```

The application demonstrates:

- Adding elements using `add()`.
- Removing elements using `remove()`.
- Searching for elements using `contains()`.
- Rejecting duplicate student names.

The `add()` method returns `false` when the specified name already exists.

### 2. HashMap

`HashMap` stores key-value pairs, where each key is unique.

```java
HashMap<Integer, String> studentMap = new HashMap<>();
```

The student ID represents the key, while the student name represents the value.

```java
studentMap.put(id, name);
```

The application demonstrates:

- Storing key-value pairs using `put()`.
- Retrieving mapped values using `get()`.
- Accessing keys using `keySet()`.
- Removing entries using `remove()`.
- Displaying stored mappings.

### 3. LinkedList

`LinkedList` is a doubly-linked list implementation that supports ordered and dynamically sized collections.

```java
LinkedList<String> studentList = new LinkedList<>();
```

The application uses it to maintain student names in insertion order.

The implemented operations include:

- Adding elements using `add()`.
- Removing elements using `remove()`.
- Traversing elements using an enhanced `for` loop.
- Creating an iterator using `iterator()`.

### 4. Iterator

An `Iterator` provides a standard mechanism for traversing collection elements.

The application uses an iterator to locate and remove a student from the linked list safely during traversal.

```java
Iterator<String> iterator = studentList.iterator();

while (iterator.hasNext()) {

    String student = iterator.next();

    if (student.equals(iteratorName)) {
        iterator.remove();
        break;
    }
}
```

Using `Iterator.remove()` allows the current element to be removed without directly modifying the linked list through another removal method during iteration.

The full application also attempts to remove the corresponding student information from the `HashSet` and `HashMap`.

---

## 📊 Data Structure Comparison

| Characteristic | HashSet | HashMap | LinkedList |
|---|---|---|---|
| Collection Type | Set | Map | List |
| Stored Data | Unique elements | Key-value pairs | Ordered elements |
| Dynamic Size | Yes | Yes | Yes |
| Ordering | Not guaranteed | Not guaranteed | Insertion order |
| Duplicate Elements | Not allowed | Repeated values allowed | Allowed |
| Unique Keys | Not applicable | Required | Not applicable |
| Indexed Access | No | No | Supported |
| Project Usage | Name uniqueness | ID-name mapping | Ordered student names |

Although `LinkedList` supports duplicate elements, the application checks the `HashSet` before adding a student to the linked list.

---

## 📈 Data Structure Performance

The following table summarises the general time complexity of common operations for the collection implementations used in this project.

| Operation | HashSet | HashMap | LinkedList |
|---|---|---|---|
| Add Element / Entry | O(1) expected | O(1) expected | O(1) at end |
| Search by Name / Value | O(1) expected | O(n) | O(n) |
| Lookup by Key | N/A | O(1) expected | N/A |
| Remove by Element / Key | O(1) expected | O(1) expected | O(n) |
| Indexed Access | N/A | N/A | O(n) |
| Full Traversal | O(n + capacity) | O(n + capacity) | O(n) |
| Iterator Removal | N/A in this project | N/A in this project | O(1) after locating the element |

The expected constant-time operations of hash-based collections depend on suitable hashing behaviour.

Searching for a student's ID by name in the current implementation requires traversing the map entries.

The complexity values describe general collection characteristics and are not measured benchmark results from this project.

---

## 🖥️ Console Menu

The application provides an interactive console interface for accessing student management operations.

```text
===== Student Management System =====
1. Add Student
2. Remove Student
3. Search Student
4. Display Students
5. Remove Student Using Iterator
6. Exit
Enter your choice:
```

### Available Operations

| Option | Operation | Description |
|---:|---|---|
| 1 | Add Student | Register a student using an ID and name. |
| 2 | Remove Student | Remove a student by name from the associated collections. |
| 3 | Search Student | Check whether a student name exists. |
| 4 | Display Students | Display student data stored in all three collections. |
| 5 | Remove Student Using Iterator | Locate and remove a student through linked list iteration. |
| 6 | Exit | Terminate the application. |

---

## ⚙️ Core Application Logic

### Student Registration

The application attempts to insert the student name into the `HashSet`.

```java
if (students.add(name)) {

    studentMap.put(id, name);
    studentList.add(name);

    System.out.println("Student added successfully.");

} else {
    System.out.println("Student already exists.");
}
```

If the name is unique, the application also stores the student's ID and name in the map and appends the name to the linked list.

### Student Searching

The application checks whether a student exists using the `HashSet.contains()` method.

```java
if (students.contains(searchName)) {
    System.out.println("Student exists.");
} else {
    System.out.println("Student does not exist.");
}
```

Search operations are case-sensitive.

### Student Removal

The application first attempts to remove the student name from the `HashSet`.

If the name exists, it then:

1. Removes the name from the linked list.
2. Searches the map for the corresponding student ID.
3. Removes the matching map entry if one is found.
4. Displays a successful removal message.

### Iterator-Based Removal

The iterator traverses the linked list until a matching student name is found.

The matching element is removed using `iterator.remove()`.

The application then attempts to remove the corresponding records from the `HashSet` and `HashMap`.

### Collection Display

Student information is displayed separately from each collection.

This demonstrates the differences between:

- Ordered list-based storage.
- Key-value map-based storage.
- Unordered set-based storage.

---

## 🔄 Application Workflow

```mermaid
graph TD
    A["Start Application"] --> B["Initialise Collections"]
    B --> C["Display Console Menu"]
    C --> D["Add Student"]
    C --> E["Remove Student"]
    C --> F["Search Student"]
    C --> G["Display Students"]
    C --> H["Remove Using Iterator"]
    C --> I["Exit Application"]
    D --> C
    E --> C
    F --> C
    G --> C
    H --> C
```

The application continuously displays the console menu until the user selects the exit option.

---

## 🔐 Data Validation & Business Rules

| Validation Rule | Current Behaviour |
|---|---|
| Duplicate Student Name | Rejects the new student record. |
| Duplicate Student ID | Not explicitly validated; an existing map value may be replaced. |
| Existing Student Search | Displays a successful existence message. |
| Unknown Student Search | Displays a student-does-not-exist message. |
| Removing an Existing Student | Removes the matching records where available. |
| Removing an Unknown Student | Displays a student-not-found message. |
| Invalid Numeric Menu Option | Displays an invalid-choice message. |
| Case Sensitivity | Names are compared using case-sensitive string matching. |
| Empty Student Name | Not explicitly validated. |
| Invalid Numeric Input | Not handled through comprehensive exception handling. |

The current implementation prevents duplicate student names but does not enforce unique student IDs across the entire application.

---

## ▶️ How to Run

### Prerequisites

- Java Development Kit (JDK 26 for the existing NetBeans build configuration)
- Apache NetBeans or another Java-compatible IDE
- Apache Ant for building through the existing Ant configuration
- Git (optional)

### 1. Clone the Repository

```bash
git clone https://github.com/SymbianDevAhmed/SelfStudy.git
cd SelfStudy
```

### 2. Configure the Project

**Using Apache NetBeans**

1. Open the project directory in NetBeans.
2. Configure the Java platform to use JDK 26.
3. Allow NetBeans to load the existing Ant project configuration.

**Using IntelliJ IDEA**

1. Open the project directory in IntelliJ IDEA.
2. Configure the Project SDK to use JDK 26.
3. Ensure that `src` is marked as the Sources Root.

### 3. Run the Application

Navigate to:

[`SelfStudy.java`](src/selfstudy/SelfStudy.java)

Run the `main()` method and select an operation from the console menu.

**Using the Command Line**

From the project root:

```bash
javac -d out src/selfstudy/SelfStudy.java
java -cp out selfstudy.SelfStudy
```

The application starts with empty collections and accepts student information through the console.

---

## 📊 Example Output

### Add Student

```text
Enter your choice: 1
Enter Student ID: 101
Enter Student Name: Ahmed
Student added successfully.
```

### Add Another Student

```text
Enter your choice: 1
Enter Student ID: 102
Enter Student Name: Mohamed
Student added successfully.
```

### Duplicate Name Detection

```text
Enter your choice: 1
Enter Student ID: 103
Enter Student Name: Ahmed
Student already exists.
```

### Search Student

```text
Enter your choice: 3
Enter Student Name to search: Ahmed
Student exists.
```

### Display Collections

```text
Enter your choice: 4

--- Students in LinkedList ---
Ahmed
Mohamed

--- Students in HashMap ---
{101=Ahmed, 102=Mohamed}

--- Students in HashSet ---
[Ahmed, Mohamed]
```

> The iteration order of `HashMap` and `HashSet` is not guaranteed. Their displayed order may differ from this example.

### Remove Student Using Iterator

```text
Enter your choice: 5
Enter Student Name to remove using Iterator: Mohamed
Student removed using Iterator.
```

### Collection State After Removal

| Collection | Before Removal | After Removal |
|---|---|---|
| HashSet | Ahmed, Mohamed | Ahmed |
| HashMap | 101=Ahmed, 102=Mohamed | 101=Ahmed |
| LinkedList | Ahmed, Mohamed | Ahmed |

---

## 🧪 Suggested Manual Test Scenarios

The following scenarios can be used to verify student management operations, collection consistency, and input validation.

| Test ID | Test Scenario | Expected Result |
|---|---|---|
| TC-01 | Add a student with a new ID and name. | Student added to all three collections. |
| TC-02 | Add another student with the same name. | Duplicate name rejected. |
| TC-03 | Add another student with the same ID but a different name. | Duplicate ID should be rejected to preserve data consistency. |
| TC-04 | Search for an existing student. | Student exists message displayed. |
| TC-05 | Search for an unknown student. | Student does not exist message displayed. |
| TC-06 | Remove an existing student by name. | Student removed from the associated collections. |
| TC-07 | Remove an unknown student. | Student not found message displayed. |
| TC-08 | Remove an existing student using an iterator. | Matching student removed safely. |
| TC-09 | Remove an unknown student using an iterator. | Student not found message displayed. |
| TC-10 | Display students after registration. | Student information displayed from all collections. |
| TC-11 | Display students after removal. | Removed student no longer appears in the collections. |
| TC-12 | Add students with names differing only in letter case. | Both names are accepted under the current case-sensitive behaviour. |
| TC-13 | Enter an empty student name. | Empty name should be rejected. |
| TC-14 | Enter an unsupported numeric menu option. | Invalid choice message displayed. |
| TC-15 | Enter non-numeric data when a student ID is requested. | Input should be handled gracefully. |
| TC-16 | Select the Exit option. | Application terminates. |

### Known Behaviour & Coverage

| Test Cases | Current Implementation |
|---|---|
| TC-01, TC-02, TC-04 to TC-12, TC-14, TC-16 | Expected to behave as specified under normal input conditions. |
| TC-03 | Duplicate IDs are not rejected and may cause inconsistent collection data. |
| TC-13 | Empty student names are not explicitly rejected. |
| TC-15 | Invalid numeric input may cause an unhandled exception. |

These scenarios are proposed manual checks based on source code analysis and desired application behaviour.

They are not recorded test execution results.

---

## 📋 Project Scope

This project focuses on understanding the Java Collections Framework and coordinating multiple data structures rather than implementing a production-ready student information system.

The current implementation stores all student information in memory and manages collection operations through a single Java class.

### Current Limitations

- No database integration or persistent storage.
- No dedicated student model class.
- Duplicate student IDs are not explicitly validated.
- Reusing a student ID may overwrite an existing map entry while retaining the previous name in other collections.
- Student names are compared using case-sensitive matching.
- Empty student names are not explicitly rejected.
- Numeric input errors are not comprehensively handled.
- Collection consistency is managed manually.
- No student editing functionality.
- No graphical user interface.
- No automated test suite or performance benchmarks.

---

## 🚀 Future Improvements

- [x] Implement unique student name storage using HashSet.
- [x] Implement student ID and name mapping using HashMap.
- [x] Implement ordered student storage using LinkedList.
- [x] Implement student searching and removal.
- [x] Implement iterator-based removal.
- [x] Implement an interactive console menu.
- [ ] Validate duplicate student IDs.
- [ ] Improve consistency across all collections.
- [ ] Introduce a dedicated Student model class.
- [ ] Implement student editing functionality.
- [ ] Improve input validation and exception handling.
- [ ] Support case-insensitive student searching.
- [ ] Add persistent data storage.
- [ ] Implement automated unit tests using JUnit.

---

## 🎯 Learning Objectives

- Understand the fundamental concepts of the Java Collections Framework.
- Explore the differences between lists, sets, and maps.
- Use HashSet to maintain unique elements.
- Use HashMap to represent key-value relationships.
- Use LinkedList to maintain ordered collections.
- Perform insertion, removal, searching, and traversal operations.
- Understand iterator behaviour and safe element removal.
- Coordinate operations across multiple data structures.
- Apply generics and wrapper types.
- Understand collection consistency and data integrity.
- Explore fundamental data structure time complexity.
- Build interactive console applications using Scanner.
- Identify edge cases and design manual test scenarios.
- Work with Apache Ant project configuration and version control.

---

## 📖 Technical References

- [Java Collections Framework – Oracle](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/package-summary.html)
- [HashSet – Java Documentation](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/HashSet.html)
- [HashMap – Java Documentation](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/HashMap.html)
- [LinkedList – Java Documentation](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/LinkedList.html)
- [Iterator – Java Documentation](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/Iterator.html)

---

## 👨‍💻 Author

**[Ahmed Gaber](https://github.com/SymbianDevAhmed)**

package selfstudy;

import java.util.HashSet;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.Scanner;

public class SelfStudy {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // HashSet: Stores student names without duplicates
        HashSet<String> students = new HashSet<>();

        // HashMap: Stores Student ID and Student Name
        HashMap<Integer, String> studentMap = new HashMap<>();

        // LinkedList: Stores students dynamically
        LinkedList<String> studentList = new LinkedList<>();

        boolean running = true;

        while (running) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display Students");
            System.out.println("5. Remove Student Using Iterator");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter Student ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = input.nextLine();

                    if (students.add(name)) {
                        studentMap.put(id, name);
                        studentList.add(name);

                        System.out.println("Student added successfully.");
                    } else {
                        System.out.println("Student already exists.");
                    }
                }

                case 2 -> {
                    System.out.print("Enter Student Name to remove: ");
                    String removeName = input.nextLine();

                    if (students.remove(removeName)) {

                        studentList.remove(removeName);

                        // Remove the corresponding ID from HashMap
                        Integer idToRemove = null;

                        for (Integer studentId : studentMap.keySet()) {
                            if (studentMap.get(studentId).equals(removeName)) {
                                idToRemove = studentId;
                                break;
                            }
                        }

                        if (idToRemove != null) {
                            studentMap.remove(idToRemove);
                        }

                        System.out.println("Student removed successfully.");

                    } else {
                        System.out.println("Student not found.");
                    }
                }

                case 3 -> {
                    System.out.print("Enter Student Name to search: ");
                    String searchName = input.nextLine();

                    if (students.contains(searchName)) {
                        System.out.println("Student exists.");
                    } else {
                        System.out.println("Student does not exist.");
                    }
                }

                case 4 -> {
                    System.out.println("\n--- Students in LinkedList ---");

                    for (String student : studentList) {
                        System.out.println(student);
                    }

                    System.out.println("\n--- Students in HashMap ---");
                    System.out.println(studentMap);

                    System.out.println("\n--- Students in HashSet ---");
                    System.out.println(students);
                }

                case 5 -> {
                    System.out.print(
                            "Enter Student Name to remove using Iterator: "
                    );

                    String iteratorName = input.nextLine();

                    Iterator<String> iterator = studentList.iterator();

                    boolean removed = false;

                    while (iterator.hasNext()) {

                        String student = iterator.next();

                        if (student.equals(iteratorName)) {

                            iterator.remove();
                            students.remove(iteratorName);

                            // Remove corresponding ID from HashMap
                            Integer idToRemove = null;

                            for (Integer studentId : studentMap.keySet()) {
                                if (studentMap.get(studentId).equals(iteratorName)) {
                                    idToRemove = studentId;
                                    break;
                                }
                            }

                            if (idToRemove != null) {
                                studentMap.remove(idToRemove);
                            }

                            removed = true;
                            System.out.println(
                                    "Student removed using Iterator."
                            );

                            break;
                        }
                    }

                    if (!removed) {
                        System.out.println("Student not found.");
                    }
                }

                case 6 -> {
                    running = false;
                    System.out.println("Goodbye!");
                }

                default -> System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
}
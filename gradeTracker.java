
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    double marks;

    Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    void display() {
        System.out.printf("%-15s %-10d %-10.2f%n",
                name, rollNo, marks);
    }
}

public class gradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Calculate Average Marks");
            System.out.println("4. Find Highest Marks");
            System.out.println("5. Find Lowest Marks");
            System.out.println("6. Display Summary Report");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter roll number: ");
                    int roll = sc.nextInt();

                    System.out.print("Enter marks (0-100): ");
                    double marks = sc.nextDouble();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid marks!");
                    } else {
                        students.add(new Student(name, roll, marks));
                        System.out.println("Student added successfully!");
                    }
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        System.out.println("\nName            Roll No    Marks");
                        System.out.println("--------------------------------------");

                        for (Student s : students) {
                            s.display();
                        }
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No records available.");
                    } else {
                        double total = 0;

                        for (Student s : students) {
                            total += s.marks;
                        }

                        System.out.printf("Average Marks: %.2f%n",
                                total / students.size());
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No records available.");
                    } else {
                        Student highest = students.get(0);

                        for (Student s : students) {
                            if (s.marks > highest.marks) {
                                highest = s;
                            }
                        }

                        System.out.println("Highest Scorer: " + highest.name);
                        System.out.println("Marks: " + highest.marks);
                    }
                    break;

                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No records available.");
                    } else {
                        Student lowest = students.get(0);

                        for (Student s : students) {
                            if (s.marks < lowest.marks) {
                                lowest = s;
                            }
                        }

                        System.out.println("Lowest Scorer: " + lowest.name);
                        System.out.println("Marks: " + lowest.marks);
                    }
                    break;

                case 6:
                    if (students.isEmpty()) {
                        System.out.println("No records available.");
                    } else {
                        double total = 0;
                        Student highest = students.get(0);
                        Student lowest = students.get(0);

                        System.out.println("\n========== SUMMARY REPORT ==========");
                        System.out.println("Name            Roll No    Marks");
                        System.out.println("--------------------------------------");

                        for (Student s : students) {
                            s.display();
                            total += s.marks;

                            if (s.marks > highest.marks) {
                                highest = s;
                            }

                            if (s.marks < lowest.marks) {
                                lowest = s;
                            }
                        }

                        System.out.println("--------------------------------------");
                        System.out.printf("Total Students: %d%n",
                                students.size());
                        System.out.printf("Average Marks: %.2f%n",
                                total / students.size());
                        System.out.println("Highest Scorer: " + highest.name
                                + " (" + highest.marks + ")");
                        System.out.println("Lowest Scorer: " + lowest.name
                                + " (" + lowest.marks + ")");
                        System.out.println("======================================");
                    }
                    break;

                case 7:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}

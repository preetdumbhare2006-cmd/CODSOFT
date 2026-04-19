import java.io.*;
import java.util.*;

class Student {
    int rollNo;
    String name;
    String grade;

    Student(int rollNo, String name, String grade) {
        this.rollNo = rollNo;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return rollNo + "," + name + "," + grade;
    }

    void display() {
        System.out.println("----------------------");
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Grade   : " + grade);
    }
}

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        loadStudents();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Remove Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    removeStudent();
                    break;
                case 6:
                    saveStudents();
                    System.out.println("Data Saved. Exiting...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 6);
    }

    static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();

        students.add(new Student(roll, name, grade));
        System.out.println("Student Added Successfully.");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students Found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    static void searchStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.rollNo == roll) {
                s.display();
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    static void updateStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.rollNo == roll) {
                System.out.print("Enter New Name: ");
                s.name = sc.nextLine();

                System.out.print("Enter New Grade: ");
                s.grade = sc.nextLine();

                System.out.println("Student Updated.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    static void removeStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).rollNo == roll) {
                students.remove(i);
                System.out.println("Student Removed.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    static void saveStudents() {
        try {
            PrintWriter pw = new PrintWriter(FILE_NAME);

            for (Student s : students) {
                pw.println(s);
            }

            pw.close();

        } catch (Exception e) {
            System.out.println("Error Saving File.");
        }
    }

    static void loadStudents() {
        try {
            File file = new File(FILE_NAME);

            if (!file.exists())
                return;

            Scanner fileReader = new Scanner(file);

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String[] data = line.split(",");

                students.add(new Student(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2]
                ));
            }

            fileReader.close();

        } catch (Exception e) {
            System.out.println("Error Loading File.");
        }
    }
}
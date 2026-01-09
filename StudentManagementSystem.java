import java.util.Scanner;

class Student {
    int roll;
    String name;
    float marks;
}

public class StudentManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student[] s = new Student[100];

        int count = 0;
        int choice;

        while (true) {
            System.out.println("\n----- Student Management System -----");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    s[count] = new Student();

                    System.out.print("Enter Roll Number: ");
                    s[count].roll = sc.nextInt();

                    System.out.print("Enter Name: ");
                    s[count].name = sc.next();

                    System.out.print("Enter Marks: ");
                    s[count].marks = sc.nextFloat();

                    count++;
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No student records available.");
                    } else {
                        System.out.println("\nRoll\tName\tMarks");
                        for (int i = 0; i < count; i++) {
                            System.out.println(
                                s[i].roll + "\t" +
                                s[i].name + "\t" +
                                s[i].marks
                            );
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number to search: ");
                    int searchRoll = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (s[i].roll == searchRoll) {
                            System.out.println("\nStudent Found:");
                            System.out.println("Roll: " + s[i].roll);
                            System.out.println("Name: " + s[i].name);
                            System.out.println("Marks: " + s[i].marks);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

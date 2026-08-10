import java.util.ArrayList;
import java.util.Scanner;

public class Stmg {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Scanner sc) {
        System.out.println("Enter the Roll number");
        int rollno = sc.nextInt();
        sc.nextLine();
        while (searchStudent(rollno) != null) {
            System.out.println("Student with this roll number already exists");
            rollno = sc.nextInt();
            sc.nextLine();
        }
        System.out.println("Enter the name");
        String name = sc.nextLine();
        System.out.println("Enter the standard");
        int standard = sc.nextInt();
        sc.nextLine();
        while (standard < 1 || standard > 12) {
            System.out.println("Invalid standard");
            standard = sc.nextInt();
            sc.nextLine();
        }
        System.out.println("Enter the stream");
        String stream = sc.nextLine();
        System.out.println("Enter the percentage");
        int percentage = sc.nextInt();
        sc.nextLine();
        while (percentage < 0 || percentage > 100) {
            System.out.println("Invalid percentage");
            percentage = sc.nextInt();
            sc.nextLine();
        }
        students.add(new Student(rollno, name, standard, stream, percentage));
        System.out.println("Student added successfully");
    }

    public void viewStudents() {
        for (Student student : students) {
            System.out.println();
            displayStudent(student);
        }
    }

    public Student searchStudent(int roll) {
        for (Student student : students) {
            if (student.getrollno() == roll) {
                return student;
            }
        }
        return null;
    }

    public void updateStudent(Scanner sc) {
        System.out.println("Enter the roll number");
        int rollno = sc.nextInt();
        sc.nextLine();
        for (Student student : students) {
            if (student.getrollno() == rollno) {
                System.out.println("Enter the new name");
                String name = sc.nextLine();
                System.out.println("Enter the new standard");
                int standard = sc.nextInt();
                sc.nextLine();
                while (standard < 1 || standard > 12) {
                    System.out.println("Invalid standard");
                    standard = sc.nextInt();
                    sc.nextLine();
                }
                System.out.println("Enter the new stream");
                String stream = sc.nextLine();
                System.out.println("Enter the new percentage");
                int percentage = sc.nextInt();
                sc.nextLine();
                while (percentage < 0 || percentage > 100) {
                    System.out.println("Invalid percentage");
                    percentage = sc.nextInt();
                    sc.nextLine();
                }
                student.setname(name);
                student.setstandard(standard);
                student.setstream(stream);
                student.setpercentage(percentage);
                System.out.println("Student updated successfully");
                break;
            }
        }
        System.out.println("Student not found");
    }

    public void deleteStudent(Scanner sc) {
        System.out.println("Enter the roll number");
        int rollno = sc.nextInt();
        sc.nextLine();
        for (Student student : students) {
            if (student.getrollno() == rollno) {
                students.remove(student);
                System.out.println("Student deleted successfully");
                break;
            }
        }
        System.out.println("Student not found");
    }

    public void displayStudent(Student s) {
        System.out.print("Roll Number: " + s.getrollno() + ", ");
        System.out.print("Name: " + s.getname() + ", ");
        System.out.print("Standard: " + s.getstandard() + ", ");
        System.out.print("Stream: " + s.getstream() + ", ");
        System.out.println("Percentage: " + s.getpercentage());
    }
}
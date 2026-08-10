import java.util.Scanner;

class Main {
    public static void displayMenu() {
        System.out.println("\n===== Student Management System =====");
        System.out.println("Enter your choice");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
    }

    public static void main(String ak[]) {
        Scanner sc = new Scanner(System.in);
        Stmg st = new Stmg();
        int choice = 0;

        while (choice != 6) {
            displayMenu();
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    st.addStudent(sc);
                    break;

                case 2:
                    st.viewStudents();
                    break;

                case 3:

                    while (true) {
                        System.out.println("Enter Roll no.");
                        int roll = sc.nextInt();
                        if (st.searchStudent(roll) != null) {
                            st.displayStudent(st.searchStudent(roll));
                            break;
                        }
                        if (st.searchStudent(roll) == null)
                            System.out.println("Student not found");
                    }
                    break;

                case 4:
                    st.updateStudent(sc);
                    break;

                case 5:
                    st.deleteStudent(sc);
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid choice");

            }
        }
        sc.close();
    }
}
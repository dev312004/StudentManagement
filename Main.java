import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n1.Add 2.View 3.Update Marks 4.Delete 5.Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Name: "); String n = sc.nextLine();
                        System.out.print("Email: "); String e = sc.nextLine();
                        System.out.print("Department: "); String d = sc.nextLine();
                        System.out.print("Marks: "); int m = sc.nextInt();
                        dao.addStudent(new Student(0, n, e, d, m));
                        break;
                    case 2:
                        for (Student s : dao.getAllStudents())
                            System.out.println(s.getId() + " | " + s.getName() + " | "
                                + s.getDepartment() + " | " + s.getMarks());
                        break;
                    case 3:
                        System.out.print("ID: "); int id = sc.nextInt();
                        System.out.print("New marks: "); int nm = sc.nextInt();
                        dao.updateMarks(id, nm);
                        break;
                    case 4:
                        System.out.print("ID: "); dao.deleteStudent(sc.nextInt());
                        break;
                    case 5:
                        System.out.println("Bye!"); sc.close(); return;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }
}

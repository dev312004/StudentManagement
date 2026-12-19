public class Student {
    private int id;
    private String name, email, department;
    private int marks;

    public Student(int id, String name, String email, String department, int marks) {
        this.id = id; this.name = name; this.email = email;
        this.department = department; this.marks = marks;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public int getMarks() { return marks; }
}

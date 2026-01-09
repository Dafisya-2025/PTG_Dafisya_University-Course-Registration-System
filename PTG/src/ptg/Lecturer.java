package ptg;

public class Lecturer extends Person {
    private String department;
    private String officeRoom;

    public Lecturer(String name, int id, String email, String department) {
        super(name, id, email);
        this.department = department;
        this.officeRoom = "Staff Room A";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Role: Lecturer | Department: " + department);
        System.out.println("---------------------------------");
    }
}
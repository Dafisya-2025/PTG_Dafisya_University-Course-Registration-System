package ptg;

public class PTG {

    public static void main(String[] args) {

        Registration regSystem = new Registration();

        Course c1 = new Course("Data Science", 30, 2.8);
        Course c2 = new Course("Data Analytics", 30, 3.0);
        Course c3 = new Course("Machine Learning", 30, 3.2);
        Course c4 = new Course("Data Structure", 30, 3.1);
        Course c5 = new Course("Social Engagement", 30, 2.7);
        Course c6 = new Course("Project Management", 30, 3.1);


        Student s1 = new Student("Dafi", 101, "101@siswa.um.edu.my", 3.7);

        Student s2 = new Student("Sultan", 102, "102@siswa.um.edu.my", 3.5);
        
        Student s3 = new Student("Fulan", 103, "103@siswa.um.edu.my", 2.8);

        Lecturer l1 = new Lecturer("Dr. Alan", 501, "alan@um.edu.my", "Computer Science");

        System.out.println("=== UNIVERSITY REGISTRATION SYSTEM ===\n");

        regSystem.registerStudent(s1, c1);

        regSystem.registerStudent(s1, c2);

        regSystem.registerStudent(s2, c3);

        regSystem.registerStudent(s2, c6);
        
        regSystem.registerStudent(s3, c4);
        
        regSystem.registerStudent(s3, c5);

        System.out.println("=== FINAL STUDENT DETAILS ===");
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
        
        System.out.println("=== FACULTY DETAILS ===");
        l1.displayInfo();
    }
}
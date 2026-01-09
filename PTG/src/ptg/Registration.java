package ptg;

public class Registration {
    

    public void registerStudent(Student student, Course course) {
        System.out.println("Processing: " + student.getName() + " -> " + course.getCourseName());


        if (course.isFull()) {
            System.out.println("   [FAILED] Course is full.");
        } 

        else if (student.getGpa() < course.getMinGpa()) {
            System.out.println("   [FAILED] GPA too low. Required: " + course.getMinGpa() + 
                               " | Student GPA: " + student.getGpa());
        } 

        else {
            course.addStudentCount(); 
            student.addCourse(course); 
            System.out.println("   [SUCCESS] Successfully enrolled!");
        }
        System.out.println(""); 
    }
}
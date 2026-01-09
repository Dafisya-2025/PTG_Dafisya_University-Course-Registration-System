package ptg;

public class Student extends Person {
    private double gpa;

    private Course[] myCourses; 
    private int courseCount; 
    private int maxCourses = 5; 

    public Student(String name, int id, String email, double gpa) {
        super(name, id, email);
        this.gpa = gpa;

        this.myCourses = new Course[maxCourses]; 
        this.courseCount = 0;
    }

    public double getGpa() {
        return gpa;
    }


    public void addCourse(Course course) {
        if (courseCount < maxCourses) {
            myCourses[courseCount] = course;
            courseCount++; 
        } else {
            System.out.println("[ERROR] Schedule is full! Cannot enroll in more courses.");
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("GPA: " + gpa);
        System.out.println("Enrolled Courses (" + courseCount + "/" + maxCourses + "): ");
        
        if (courseCount == 0) {
            System.out.println(" - No courses enrolled yet.");
        } else {

            for (int i = 0; i < courseCount; i++) {
                System.out.println(" - " + myCourses[i].getCourseName());
            }
        }
        System.out.println("---------------------------------");
    }
}
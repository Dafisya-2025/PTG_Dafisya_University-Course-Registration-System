package ptg;

public class Course {
    private String courseName;
    private int capacity;
    private int enrolledCount;
    private double minGpa; 

    public Course(String courseName, int capacity, double minGpa) {
        this.courseName = courseName;
        this.capacity = capacity;
        this.minGpa = minGpa;
        this.enrolledCount = 0;
    }


    public String getCourseName() { 
        return courseName; 
    }
    
    public double getMinGpa() { 
        return minGpa; 
    }


    public boolean isFull() {
        if (enrolledCount >= capacity) {
            return true;
        } else {
            return false;
        }
    }

    public void addStudentCount() {
        this.enrolledCount++;
    }
}
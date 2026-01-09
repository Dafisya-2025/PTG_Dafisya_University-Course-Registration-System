package ptg;

public class Person {

    protected String name;
    protected int id;
    protected String email;

    // Constructor
    public Person(String name, int id, String email) {
        this.name = name;
        this.id = id;
        this.email = email;
    }


    public String getName() {
        return name;
    }


    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name);
    }
}
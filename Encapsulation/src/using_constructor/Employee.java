package using_constructor;
public class Employee {

    private int id;
    private String name;

    // Constructor 
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters 
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Setters 
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Sujith");

    // Initial values 
        System.out.println("Before modification:");
        System.out.println("ID: " + e1.getId());
        System.out.println("Name: " + e1.getName());

    // Modify values 
        e1.setId(102);
        e1.setName("Sanjay");

        System.out.println("\nAfter modification:");
        System.out.println("ID: " + e1.getId());
        System.out.println("Name: " + e1.getName());
    }
}
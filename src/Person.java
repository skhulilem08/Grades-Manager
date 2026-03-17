public class Person {
    private String fullNames;
    private String id;

    public Person(String fullNames, String id) {
        this.fullNames = fullNames;
        this.id = id;
    }

    public String getFullNames() {
        return this.fullNames;
    }

    public String getId() {
        return this.id;
    }

// --- DISPLAY STUDENT DETAILS    
    public void displayDetails() {
        System.out.println("FULL NAMES: " + getFullNames());
        System.out.println("STUDENT NUMBER: " + getId());
    }
}
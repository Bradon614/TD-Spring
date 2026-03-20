package td.spring.td3httpresponses;

public class Student {
    private String references;
    private String firstName;
    private String lastName;
    private int age;

    public Student(String references, String firstName, String lastName, int age) {
        this.references = references;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public String getReferences() {
        return references;
    }

    public void setReferences(String references) {
        this.references = references;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

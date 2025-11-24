package model;

/**
 * Abstract base class representing a person.
 */
public abstract class Person {
    protected String name;
    protected String email;

    public Person() {
        this.name = "";
        this.email = "";
    }

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Abstract method to be overridden by subclasses
    public abstract void displayInfo();

    // Getters & Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

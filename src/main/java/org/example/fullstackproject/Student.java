package org.example.fullstackproject;

import javafx.beans.property.SimpleStringProperty;

public class Student {

    private final SimpleStringProperty id;
    private final SimpleStringProperty firstName;
    private final SimpleStringProperty lastName;
    private final SimpleStringProperty department;
    private final SimpleStringProperty major;
    private final SimpleStringProperty email;

    public Student(String id, String firstName, String lastName,
                   String department, String major, String email) {

        this.id = new SimpleStringProperty(id);
        this.firstName = new SimpleStringProperty(firstName);
        this.lastName = new SimpleStringProperty(lastName);
        this.department = new SimpleStringProperty(department);
        this.major = new SimpleStringProperty(major);
        this.email = new SimpleStringProperty(email);
    }

    public String getId() { return id.get(); }
    public String getFirstName() { return firstName.get(); }
    public String getLastName() { return lastName.get(); }
    public String getDepartment() { return department.get(); }
    public String getMajor() { return major.get(); }
    public String getEmail() { return email.get(); }
}
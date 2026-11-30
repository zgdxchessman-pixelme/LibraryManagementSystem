/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarymanagement;

public class Student extends Person {

    private String course;

    // Constructor
    public Student(String name, int id, String course) {

        super(name, id);
        this.course = course;
    }

    // Getter
    public String getCourse() {
        return course;
    }

    // Method Overriding
    @Override
    public void displayDetails() {

        System.out.println("Student Details");
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Course: " + course);
    }
}


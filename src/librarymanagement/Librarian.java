/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package librarymanagement;

public class Librarian extends Person {

    private String username;

    // Constructor
    public Librarian(String name, int id, String username) {

        super(name, id);
        this.username = username;
    }

    // Method Overriding
    @Override
    public void displayDetails() {

        System.out.println("Librarian Details");
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Username: " + username);
    }
}

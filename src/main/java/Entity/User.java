// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package Entity;

import Entity.Credentials;

public class User {
    private int userId;
    private String firstName;
    private String lastName;
    private Credentials credentials;

    public User() {
    }

    public User(int userId, String firstName, String lastName, Credentials credentials) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.credentials = credentials;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Credentials getCredentials() {
        return this.credentials;
    }

    public void setCredentials(Credentials credentials) {
        this.credentials = credentials;
    }

    public String toString() {
        return "User{userId=" + this.userId + ", firstName='" + this.firstName + '\'' + ", lastName='" + this.lastName + '\'' + '}';
    }
}

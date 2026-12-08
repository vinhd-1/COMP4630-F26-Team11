/* Primary developers: Leo Dang.
 * Purpose: Hold the employee record shared by the roster, forms and schedule. */
package com.example.shiftmanage;

public class Employee {
    private long id;
    private String name;
    private String role;
    private String contactInfo;
    private boolean isActive;

    public Employee() {
    }

    public Employee(long id, String name, String role, String contactInfo, boolean isActive) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.contactInfo = contactInfo;
        this.isActive = isActive;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getContactInfo() { return contactInfo; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}
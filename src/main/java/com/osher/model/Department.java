package com.osher.model;

public class Department {
    private int departmentId;
    private String departmentName;
    private String contactNumber;

    public Department() {}

    public Department(int departmentId, String departmentName, String contactNumber) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.contactNumber = contactNumber;
    }

    public int getDepartmentId() { return departmentId; }
    public void setDepartmentId(int departmentId) { this.departmentId = departmentId; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
}

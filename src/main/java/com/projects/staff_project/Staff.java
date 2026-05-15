package com.projects.staff_project;

public class Staff {
    private String id;
    private String staffName;
    private String staffTitle;
    private double staffSalary;

    public Staff() {};

    public Staff(String id,String staffName, String staffTitle, double staffSalary) {
        this.id = id;
        this.staffName = staffName;
        this.staffTitle = staffTitle;
        this.staffSalary = staffSalary;
    }

    public String getId() {
        return id;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public String getStaffTitle() {
        return staffTitle;
    }

    public void setStaffTitle(String staffTitle) {
        this.staffTitle = staffTitle;
    }

    public double getStaffSalary() {
        return staffSalary;
    }

    public void setStaffSalary(double staffSalary) {
        this.staffSalary = staffSalary;
    }
}

package com.employee;

public class Employee {
    private int employeeId;
    private String employeeName;
    private int age;
    private String department;
    private String designation;
    private double salary;
    private int experience;
    public Employee() {
    }
    public Employee(int employeeId, String employeeName,
                    int age, String department, String designation,
                    double salary, int experience) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.age = age;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.experience = experience;
    }
    public int getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
    public String getEmployeeName() {
        return employeeName;
    }
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getDesignation() {
        return designation;
    }
    public void setDesignation(String designation) {
        this.designation = designation;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public int getExperience() {
        return experience;
    }
    public void setExperience(int experience) {
        this.experience = experience;
    }
    public double calculateAnnualSalary() {
        return salary * 12;
    }
    public void displayEmployee() {
        System.out.println("----------------------------------------");
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Age           : " + age);
        System.out.println("Department    : " + department);
        System.out.println("Designation   : " + designation);
        System.out.printf("Monthly Salary: %.2f%n", salary);
        System.out.println("Experience    : " + experience + " Years");
        System.out.printf("Annual Salary : %.2f%n", calculateAnnualSalary());
        System.out.println("----------------------------------------");
    }
}
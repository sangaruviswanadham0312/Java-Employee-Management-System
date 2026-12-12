package com.employee;

import java.util.HashMap;
import java.util.Scanner;
public class EmployeeServiceImpl implements EmployeeService {
    private final HashMap<Integer, Employee> employees = new HashMap<>();
    private final Scanner sc;
    public EmployeeServiceImpl(Scanner sc) {
        this.sc = sc;
    }
    @Override
    public void addEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (employees.containsKey(id)) {
            System.out.println("Employee ID Already Exists!");
            return;
        }
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Employee Age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Department: ");
        String department = sc.nextLine();
        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();
        System.out.print("Enter Monthly Salary: ");
        double salary = Double.parseDouble(sc.nextLine());
        System.out.print("Enter Experience: ");
        int experience = Integer.parseInt(sc.nextLine());
        if (!isValid(id, name, age, department,
                     designation, salary, experience)) {
            System.out.println("Invalid Employee Details!");
            return;
        }
        Employee employee = new Employee(
                id, name, age, department,
                designation, salary, experience
        );
        employees.put(id, employee);
        System.out.println("Employee Added Successfully!");
    }
    @Override
    public void searchEmployee() {
        System.out.print("Enter Employee ID to Search: ");
        int id = Integer.parseInt(sc.nextLine());
        Employee employee = employees.get(id);
        if (employee != null) {
            System.out.println("Employee Found!");
            employee.displayEmployee();
        } else {

            System.out.println("Employee Not Found!");
        }
    }
    @Override
    public void updateEmployee() {
        System.out.print("Enter Employee ID to Update: ");
        int id = Integer.parseInt(sc.nextLine());
        Employee employee = employees.get(id);
        if (employee == null) {
            System.out.println("Employee Not Found!");
            return;
        }
        System.out.print("Enter New Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter New Age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Enter New Department: ");
        String department = sc.nextLine();
        System.out.print("Enter New Designation: ");
        String designation = sc.nextLine();
        System.out.print("Enter New Monthly Salary: ");
        double salary = Double.parseDouble(sc.nextLine());
        System.out.print("Enter New Experience: ");
        int experience = Integer.parseInt(sc.nextLine());
        if (!isValid(id, name, age, department,
                     designation, salary, experience)) {
            System.out.println("Invalid Employee Details!");
            return;
        }
        employee.setEmployeeName(name);
        employee.setAge(age);
        employee.setDepartment(department);
        employee.setDesignation(designation);
        employee.setSalary(salary);
        employee.setExperience(experience);
        System.out.println("Employee Updated Successfully!");
    }
    @Override
    public void deleteEmployee() {
        System.out.print("Enter Employee ID to Delete: ");
        int id = Integer.parseInt(sc.nextLine());
        Employee employee = employees.remove(id);
        if (employee != null) {
            System.out.println("Employee Deleted Successfully!");
        } else {
            System.out.println("Employee Not Found!");
        }
    }
    @Override
    public void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No Employees Available!");
            return;
        }
        System.out.println("\n========== ALL EMPLOYEES ==========");
        for (Employee employee : employees.values()) {
            employee.displayEmployee();
        }
        System.out.println("Total Employees: " + employees.size());
    }
    @Override
    public void calculateAnnualSalary() {
        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());
        Employee employee = employees.get(id);
        if (employee != null) {
            System.out.println("Employee Name: " + employee.getEmployeeName());
            System.out.printf("Monthly Salary: %.2f%n",employee.getSalary());
            System.out.printf("Annual Salary: %.2f%n", employee.calculateAnnualSalary());
        } else {
            System.out.println("Employee Not Found!");
        }
    }
    private boolean isValid(int id, String name, int age,String department, String designation,double salary, int experience) {
        return id > 0
                && !name.isBlank()
                && age >= 18
                && age <= 100
                && !department.isBlank()
                && !designation.isBlank()
                && Double.isFinite(salary)
                && salary > 0
                && Double.isFinite(salary * 12)
                && experience >= 0
                && experience <= age - 18;
    }
}
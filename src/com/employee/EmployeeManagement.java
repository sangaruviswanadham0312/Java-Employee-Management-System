package com.employee;

import java.util.Scanner;

public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeServiceImpl(sc);
        int choice = 0;
        do {

            System.out.println("\n========================================");
            System.out.println("       EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Display All Employees");
            System.out.println("6. Calculate Annual Salary");
            System.out.println("7. Exit");

            System.out.println("========================================");
            System.out.print("Enter Your Choice: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
               switch (choice) {
                    case 1:
                        service.addEmployee();
                        break;
                    case 2:
                        service.searchEmployee();
                        break;
                    case 3:
                        service.updateEmployee();
                        break;
                    case 4:
                        service.deleteEmployee();
                        break;
                    case 5:
                        service.displayAllEmployees();
                       break;
                    case 6:
                        service.calculateAnnualSalary();
                        break;

                    case 7:
                        System.out.println("Thank You for Using Employee Management System!");
                        break;
                    default:
                        System.out.println("Invalid Choice! Please Try Again.");
                }
            } catch (NumberFormatException e) {

                System.out.println("Invalid Input! Please Enter Valid Numbers.");
            }
        } while (choice != 7);

        sc.close();
    }
}
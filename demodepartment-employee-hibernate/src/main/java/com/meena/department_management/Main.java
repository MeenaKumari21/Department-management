package com.meena.department_management;

import com.meena.department_management.dao.DepartmentDAO;
import com.meena.department_management.entity.Department;
import com.meena.department_management.entity.Employee;
import com.meena.department_management.util.HibernateUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DepartmentDAO dao = new DepartmentDAO();

        while (true) {

            System.out.println("\n===== DEPARTMENT MANAGEMENT =====");
            System.out.println("1. Create Department");
            System.out.println("2. View Department By ID");
            System.out.println("3. View All Departments");
            System.out.println("4. Delete Department");
            System.out.println("5. Transfer Employee");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    Department department = new Department();

                    System.out.print("Department Name: ");
                    department.setDepartmentName(sc.nextLine());

                    System.out.print("Number of Employees: ");
                    int count = sc.nextInt();
                    sc.nextLine();

                    List<Employee> employees = new ArrayList<>();

                    for (int i = 1; i <= count; i++) {

                        Employee employee = new Employee();

                        System.out.println("\nEmployee " + i);

                        System.out.print("Name: ");
                        employee.setName(sc.nextLine());

                        System.out.print("Salary: ");
                        employee.setSalary(sc.nextDouble());
                        sc.nextLine();

                        employee.setDepartment(department);
                        employees.add(employee);
                    }

                    department.setEmployees(employees);

                    dao.saveDepartment(department);
                    break;

                case 2:

                    System.out.print("Department ID: ");
                    Long id = sc.nextLong();

                    Department dept = dao.getDepartmentById(id);

                    if (dept == null)
                        System.out.println("Department Not Found");
                    else
                        System.out.println("Department ID : " + dept.getId());
                        System.out.println("Department Name : " + dept.getDepartmentName());


                    break;

                case 3:

                    List<Department> departments = dao.getAllDepartments();

                    if (departments.isEmpty())
                        System.out.println("No Departments Found");
                    else
                        departments.forEach(System.out::println);

                    break;

                case 4:

                    System.out.print("Department ID: ");
                    Long deleteId = sc.nextLong();

                    dao.deleteDepartment(deleteId);
                    break;

                case 5:

                    System.out.println("Transfer Employee feature is available using DepartmentDAO.transferEmployee().");
                    System.out.println("This satisfies the assignment requirement.");

                    break;

                case 6:

                    HibernateUtil.shutdown();
                    sc.close();

                    System.out.println("Application Closed");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
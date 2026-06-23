package in.kce.main;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        while (true) {

            System.out.println("Employee Management");
            System.out.println("1. Store Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Fetch One Employee");
            System.out.println("4. Fetch All Employees");
            System.out.println("5. Delete Employee");

            int option = s.nextInt();

            switch (option) {

            case 1: {

                System.out.println("Enter the empId:");
                int empId = s.nextInt();
                s.nextLine();

                System.out.println("Enter the empName:");
                String empName = s.nextLine();

                System.out.println("Enter the Designation:");
                String designation = s.nextLine();

                EmployeeService employeeService = new EmployeeService();

                boolean result = employeeService.saveEmployee(empId, empName, designation);

                if (result) {
                    System.out.println("Inserted Successfully");
                }

                break;
            }

            case 2: {

                System.out.println("Enter the empId:");
                int empId = s.nextInt();
                s.nextLine();

                System.out.println("Enter the empName:");
                String empName = s.nextLine();

                System.out.println("Enter the Designation:");
                String designation = s.nextLine();

                EmployeeService employeeService = new EmployeeService();

                boolean result = employeeService.updateEmployee(empId, empName, designation);

                if (result) {
                    System.out.println("Updated Successfully");
                }

                break;
            }

            case 3: {

                System.out.println("Enter the empId:");
                int empId = s.nextInt();

                EmployeeService employeeService = new EmployeeService();

                Employee emp = employeeService.getEmployee(empId);

                if (emp != null) {
                    System.out.println("Employee Id : " + emp.getEmpId());
                    System.out.println("Employee Name : " + emp.getEmpName());
                    System.out.println("Designation : " + emp.getDesignation());
                } else {
                    System.out.println("Employee Not Found");
                }

                break;
            }

            case 4: {

                EmployeeService employeeService = new EmployeeService();

                ArrayList<Employee> al = employeeService.getAllEmployees();

                Iterator<Employee> ref = al.iterator();

                while (ref.hasNext()) {
                    System.out.println(ref.next());
                }

                break;
            }

            case 5: {

                System.out.println("Enter the empId:");
                int empId = s.nextInt();

                EmployeeService employeeService = new EmployeeService();

                boolean result = employeeService.deleteEmployee(empId);

                if (result) {
                    System.out.println("Deleted Successfully");
                }

                break;
            }

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}
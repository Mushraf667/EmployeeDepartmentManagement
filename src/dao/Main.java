
package dao;
import model.*;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    static Scanner sc=new Scanner(System.in);
    static EmployeeDAO dao=new EmployeeDAO();
    static ArrayList<Employee> employeeList=new ArrayList<>();
    public static void loadEmployees() {
        employeeList=dao.getAllEmployees();
        System.out.println("Employees Loaded Successfully");
    }
    public static void displayAllEmployees() {
        if(employeeList.isEmpty()) {
            System.out.println("No Employees Available");
            return;
        }
        System.out.println("========== ALL EMPLOYEES ==========");
        for(Employee e:employeeList) {
            System.out.println(e);
        }
    }
    public static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id=sc.nextInt();
        sc.nextLine();
        if(dao.searchEmployee(id)!=null) {
            System.out.println("Employee ID Already Exists");
            return;
        }
        System.out.print("Enter Employee Name: ");
        String name=sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary=sc.nextDouble();
        if(salary<=0) {
            System.out.println("Invalid Salary");
            return;
        }
        System.out.print("Enter Department ID: ");
        int deptId=sc.nextInt();
        sc.nextLine();
        System.out.println("1. Developer");
        System.out.println("2. Tester");
        System.out.println("3. Manager");
        System.out.print("Select Employee Role: ");
        int role=sc.nextInt();
        Employee e;
        switch(role) {
            case 1:
                e=new Developer(id,name,salary,deptId);
                break;
            case 2:
                e=new Tester(id,name,salary,deptId);
                break;
            case 3:
                e=new Manager(id,name,salary,deptId);
                break;
            default:
                System.out.println("Invalid Employee Role");
                return;
        }
        if(dao.addEmployee(e)) {
            employeeList.add(e);
            System.out.println("Employee Added Successfully");
        } else {
            System.out.println("Employee Addition Failed");
        }
    }
    public static void searchEmployee() {
        System.out.print("Enter Employee ID: ");
        int id=sc.nextInt();
        Employee e=dao.searchEmployee(id);
        if(e!=null) {
            System.out.println(e);
        } else {
            System.out.println("Employee Not Found");
        }
    }
    public static void displayDepartmentWise() {
        System.out.print("Enter Department ID: ");
        int deptId=sc.nextInt();
        ArrayList<Employee> employees=dao.getEmployeesByDepartment(deptId);
        if(employees.isEmpty()) {
            System.out.println("No Employees Found In This Department");
            return;
        }
        System.out.println("========== DEPARTMENT EMPLOYEES ==========");
        for(Employee e:employees) {
            System.out.println(e);
        }
    }
    public static void displayEmployeesWithDepartments() {
        dao.displayEmployeesWithDepartments();
    }
    public static void calculateBonuses() {
        if(employeeList.isEmpty()) {
            System.out.println("No Employees Available");
            return;
        }
        System.out.println("========== EMPLOYEE BONUSES ==========");
        for(Employee e:employeeList) {
            System.out.println("Employee: "+e.getEmployeeName()+" | Role: "+e.getRole()+" | Salary: "+e.getSalary()+" | Bonus: "+e.calculateBonus());
        }
    }
    public static void main(String[] args) {
        loadEmployees();
        int choice=0;
        do {
            System.out.println("\n======================================");
            System.out.println("     EMPLOYEE DEPARTMENT MANAGEMENT");
            System.out.println("======================================");
            System.out.println("1. Display All Employees");
            System.out.println("2. Add Employee");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Display Employees Department Wise");
            System.out.println("5. Display Employees With Department Names");
            System.out.println("6. Calculate Employee Bonuses");
            System.out.println("7. Reload Employees");
            System.out.println("8. Exit");
            System.out.print("Enter Your Choice: ");
            if(!sc.hasNextInt()) {
                System.out.println("Please Enter A Valid Number");
                sc.nextLine();
                continue;
            }
            choice=sc.nextInt();
            switch(choice) {
                case 1:
                    displayAllEmployees();
                    break;
                case 2:
                    addEmployee();
                    break;
                case 3:
                    searchEmployee();
                    break;
                case 4:
                    displayDepartmentWise();
                    break;
                case 5:
                    displayEmployeesWithDepartments();
                    break;
                case 6:
                    calculateBonuses();
                    break;
                case 7:
                    loadEmployees();
                    break;
                case 8:
                    System.out.println("Thank You For Using Employee Department Management System");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        } while(choice!=8);
        sc.close();
    }
}

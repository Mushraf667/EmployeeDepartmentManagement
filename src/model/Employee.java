
package model;
public class Employee {
    private int employeeId;
    private String employeeName;
    private double salary;
    private int departmentId;
    public Employee(int employeeId,String employeeName,double salary,int departmentId) {
        this.employeeId=employeeId;
        this.employeeName=employeeName;
        this.salary=salary;
        this.departmentId=departmentId;
    }
    public int getEmployeeId() {
        return employeeId;
    }
    public String getEmployeeName() {
        return employeeName;
    }
    public double getSalary() {
        return salary;
    }
    public int getDepartmentId() {
        return departmentId;
    }
    public void setEmployeeName(String employeeName) {
        this.employeeName=employeeName;
    }
    public void setSalary(double salary) {
        this.salary=salary;
    }
    public void setDepartmentId(int departmentId) {
        this.departmentId=departmentId;
    }
    public double calculateBonus() {
        return salary*0.05;
    }
    public String getRole() {
        return "Employee";
    }
    @Override
    public String toString() {
        return "Employee ID: "+employeeId+" | Name: "+employeeName+" | Salary: "+salary+" | Department ID: "+departmentId+" | Role: "+getRole();
    }
}
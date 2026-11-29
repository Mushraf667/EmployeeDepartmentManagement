
package model;
public class Manager extends Employee {
    public Manager(int employeeId,String employeeName,double salary,int departmentId) {
        super(employeeId,employeeName,salary,departmentId);
    }
    @Override
    public double calculateBonus() {
        return getSalary()*0.20;
    }
    @Override
    public String getRole() {
        return "Manager";
    }
}
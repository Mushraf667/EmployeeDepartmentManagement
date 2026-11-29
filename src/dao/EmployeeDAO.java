
package dao;
import model.*;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
public class EmployeeDAO {
    public boolean addEmployee(Employee e) {
        String sql="INSERT INTO employees(employee_id,employee_name,salary,department_id,role) VALUES(?,?,?,?,?)";
        try(Connection con=DBConnection.getConnection();PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,e.getEmployeeId());
            ps.setString(2,e.getEmployeeName());
            ps.setDouble(3,e.getSalary());
            ps.setInt(4,e.getDepartmentId());
            ps.setString(5,e.getRole());
            return ps.executeUpdate()>0;
        } catch(SQLException ex) {
            System.out.println("Insert Failed: "+ex.getMessage());
            return false;
        }
    }
    public ArrayList<Employee> getAllEmployees() {
        ArrayList<Employee> employees=new ArrayList<>();
        String sql="SELECT * FROM employees ORDER BY employee_id";
        try(Connection con=DBConnection.getConnection();PreparedStatement ps=con.prepareStatement(sql);ResultSet rs=ps.executeQuery()) {
            while(rs.next()) {
                int id=rs.getInt("employee_id");
                String name=rs.getString("employee_name");
                double salary=rs.getDouble("salary");
                int deptId=rs.getInt("department_id");
                String role=rs.getString("role");
                Employee e=createEmployee(id,name,salary,deptId,role);
                employees.add(e);
            }
        } catch(SQLException ex) {
            System.out.println("Retrieval Failed: "+ex.getMessage());
        }
        return employees;
    }
    private Employee createEmployee(int id,String name,double salary,int deptId,String role) {
        if(role.equalsIgnoreCase("Developer")) {
            return new Developer(id,name,salary,deptId);
        }
        if(role.equalsIgnoreCase("Tester")) {
            return new Tester(id,name,salary,deptId);
        }
        if(role.equalsIgnoreCase("Manager")) {
            return new Manager(id,name,salary,deptId);
        }
        return new Employee(id,name,salary,deptId);
    }
    public Employee searchEmployee(int id) {
        String sql="SELECT * FROM employees WHERE employee_id=?";
        try(Connection con=DBConnection.getConnection();PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,id);
            try(ResultSet rs=ps.executeQuery()) {
                if(rs.next()) {
                    return createEmployee(rs.getInt("employee_id"),rs.getString("employee_name"),rs.getDouble("salary"),rs.getInt("department_id"),rs.getString("role"));
                }
            }
        } catch(SQLException ex) {
            System.out.println("Search Failed: "+ex.getMessage());
        }
        return null;
    }
    public ArrayList<Employee> getEmployeesByDepartment(int departmentId) {
        ArrayList<Employee> employees=new ArrayList<>();
        String sql="SELECT * FROM employees WHERE department_id=? ORDER BY employee_id";
        try(Connection con=DBConnection.getConnection();PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,departmentId);
            try(ResultSet rs=ps.executeQuery()) {
                while(rs.next()) {
                    employees.add(createEmployee(rs.getInt("employee_id"),rs.getString("employee_name"),rs.getDouble("salary"),rs.getInt("department_id"),rs.getString("role")));
                }
            }
        } catch(SQLException ex) {
            System.out.println("Department Retrieval Failed: "+ex.getMessage());
        }
        return employees;
    }
    public void displayEmployeesWithDepartments() {
        String sql="SELECT e.employee_id,e.employee_name,e.salary,e.role,d.department_name FROM employees e INNER JOIN departments d ON e.department_id=d.department_id ORDER BY d.department_name,e.employee_name";
        try(Connection con=DBConnection.getConnection();PreparedStatement ps=con.prepareStatement(sql);ResultSet rs=ps.executeQuery()) {
            System.out.println("========== EMPLOYEES WITH DEPARTMENTS ==========");
            while(rs.next()) {
                System.out.println("Employee ID: "+rs.getInt("employee_id")+" | Name: "+rs.getString("employee_name")+" | Salary: "+rs.getDouble("salary")+" | Role: "+rs.getString("role")+" | Department: "+rs.getString("department_name"));
            }
        } catch(SQLException ex) {
            System.out.println("JOIN Failed: "+ex.getMessage());
        }
    }
}

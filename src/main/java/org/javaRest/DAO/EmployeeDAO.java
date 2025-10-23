package org.javaRest.DAO;

import org.javaRest.Database.db_connection;
import org.javaRest.Model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    public void addEmployee(Employee emp) throws Exception{
        String sql = "Insert into empl(name, age) value(?,?)";
        try (Connection conn = db_connection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1,emp.getName());
            ps.setInt(2, emp.getAge());
            ps.executeUpdate();
        }
    }

    public List<Employee> getAllEmpl() throws Exception {
        List<Employee> empl = new ArrayList<>();
        String sql = "SELECT * FROM empl";
        try (Connection conn = db_connection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                empl.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age")
                ));
            }
        }
        return empl;
    }

}

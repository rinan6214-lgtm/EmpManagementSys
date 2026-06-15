package com.ems.dao;

import com.ems.util.DBConnection;
import java.sql.*;
import java.util.*;

public class EmployeeDAO {
    
    // Validate sort columns to prevent SQL Injection
    private static final List<String> VALID_COLUMNS = Arrays.asList("name", "department", "salary");

    public List<Map<String, Object>> getEmployees(int page, int limit, String sortCol) {
        List<Map<String, Object>> list = new ArrayList<>();
        int offset = (page - 1) * limit;
        if (sortCol == null || !VALID_COLUMNS.contains(sortCol.toLowerCase())) sortCol = "emp_id";

        String sql = "SELECT * FROM employees ORDER BY " + sortCol + " LIMIT ? OFFSET ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> emp = new HashMap<>();
                emp.put("id", rs.getInt("emp_id"));
                emp.put("name", rs.getString("name"));
                emp.put("department", rs.getString("department"));
                emp.put("salary", rs.getDouble("salary"));
                emp.put("email", rs.getString("email"));
                list.add(emp);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean addEmployee(String name, String dept, double salary, String email) {
        String sql = "INSERT INTO employees (name, department, salary, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, dept);
            ps.setDouble(3, salary);
            ps.setString(4, email);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
    
 // --- NEW: For Delete Operation ---
    public boolean deleteEmployee(int empId) {
        String sql = "DELETE FROM employees WHERE emp_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, empId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // --- NEW: For Edit Operation (Fetch existing data) ---
    public Map<String, Object> getEmployeeById(int empId) {
        String sql = "SELECT * FROM employees WHERE emp_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Map<String, Object> emp = new HashMap<>();
                emp.put("id", rs.getInt("emp_id"));
                emp.put("name", rs.getString("name"));
                emp.put("department", rs.getString("department"));
                emp.put("salary", rs.getDouble("salary"));
                emp.put("email", rs.getString("email"));
                return emp;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    // --- NEW: For Edit Operation (Save updated data) ---
    public boolean updateEmployee(int empId, String name, String dept, double salary, String email) {
        String sql = "UPDATE employees SET name=?, department=?, salary=?, email=? WHERE emp_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, dept);
            ps.setDouble(3, salary);
            ps.setString(4, email);
            ps.setInt(5, empId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}
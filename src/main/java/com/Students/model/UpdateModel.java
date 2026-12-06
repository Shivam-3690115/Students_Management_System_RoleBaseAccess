package com.Students.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.Students.config.Config;

public class UpdaeModel {
    public static int UpdateName(int id , String name) throws SQLException{
        int AffectedRows = 0 ;
        String sql = "UPDATE Student_MS_DB SET FullName = ? WHERE id = ?";
        try (Connection con = Config.getConnection();
            PreparedStatement ps = con.prepareStatement(sql) ) {
                ps.setString(1, name);
                ps.setInt(2, id);
                AffectedRows = ps.executeUpdate();
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return AffectedRows;
    }
    public static int UpdateAge(int id , int age) throws SQLException{
        int AffectedRows = 0 ;
        String sql = "UPDATE Student_MS_DB SET age = ? WHERE id = ?";
        try (Connection con = Config.getConnection();
            PreparedStatement ps = con.prepareStatement(sql) ) {
                ps.setInt(1, age);
                ps.setInt(2, id);
                AffectedRows = ps.executeUpdate();
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return AffectedRows;
    }
    public static int UpdateEmail(int id , String email) throws SQLException{
        int AffectedRows = 0 ;
        String sql = "UPDATE Student_MS_DB SET Email = ? WHERE id = ?";
        try (Connection con = Config.getConnection();
            PreparedStatement ps = con.prepareStatement(sql) ) {
                ps.setString(1, email);
                ps.setInt(2, id);
                AffectedRows = ps.executeUpdate();
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return AffectedRows;
    }
    public static int UpdateDepartment(int id , String Department) throws SQLException{
        int AffectedRows = 0 ;
        String sql = "UPDATE Student_MS_DB SET Department = ? WHERE id = ?";
        try (Connection con = Config.getConnection();
            PreparedStatement ps = con.prepareStatement(sql) ) {
                ps.setString(1, Department);
                ps.setInt(2, id);
                AffectedRows = ps.executeUpdate();
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return AffectedRows;
    }
    public static int UpdateGrade(int id , String grade) throws SQLException{
        int AffectedRows = 0 ;
        String sql = "UPDATE Student_MS_DB SET Grades = ? WHERE id = ?";
        try (Connection con = Config.getConnection();
            PreparedStatement ps = con.prepareStatement(sql) ) {
                ps.setString(1, grade);
                ps.setInt(2, id);
                AffectedRows = ps.executeUpdate();
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return AffectedRows;
    }

    
}

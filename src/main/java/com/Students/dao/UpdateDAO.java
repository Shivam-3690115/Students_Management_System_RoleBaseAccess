package com.Students.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.Students.config.Config;
import com.Students.model.Students;
import com.Students.model.UpdaeModel;
// import com.Students.model.ArrayObj;

public class UpdateDAO {

    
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

   
    /* static Scanner sc = new Scanner(System.in);
    public static void UpdateStudent(){
        try {
            System.out.print("Enter the id To Update Student Info : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter The Index Number Of Your Choise To Update The Student : \n 1. Update Name. \n 2. Update Age. \n 3. Update Email. \n 4. Update Department. \n 5. update Grades. \n 6. Cancel Opration. \n -> ");
        int choise = sc.nextInt();
        sc.nextLine();
        int AffectRow = 0;
        switch (choise) {
            case 1:
                System.out.print(" Enter The Updated Name : ");
                String name = sc.nextLine();
                AffectRow = UpdaeModel.UpdateName(id, name);
                System.out.println(AffectRow+" Rows Affected!!!");
                break;
            case 2:
                System.out.print(" Enter The Updated Age : ");
                int age = sc.nextInt();
                sc.nextLine();
                AffectRow = UpdaeModel.UpdateAge(id, age);
                System.out.println(AffectRow+" Rows Affected!!!");
                break;
            case 3:
                System.out.print(" Enter The Updated Email : ");
                String email = sc.nextLine();
                AffectRow = UpdaeModel.UpdateEmail(id, email);
                System.out.println(AffectRow+" Rows Affected!!!");
                break;
            case 4:
                System.out.print(" Enter The Updated Department : ");
                String department = sc.nextLine();
                AffectRow = UpdaeModel.UpdateDepartment(id, department);
                System.out.println(AffectRow+" Rows Affected!!!");
                break;
            case 5:
                System.out.print(" Enter The Updated Grade : ");
                String grade = sc.nextLine();
                AffectRow = UpdaeModel.UpdateGrade(id, grade);
                System.out.println(AffectRow+" Rows Affected!!!");
                break;
            case 6:
                System.out.println(" Canceling The Opration!!!");
                break;
            default:
                break;
        }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    } */
}

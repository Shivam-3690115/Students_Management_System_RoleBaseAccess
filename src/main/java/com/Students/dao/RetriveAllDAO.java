package com.Students.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.Students.config.Config;
import com.Students.model.Students;

public class RetriveAllDAO {
    public static List<Students> RetriveAll() throws SQLException{
        List<Students> students = new ArrayList<>();
        String sql = "SELECT * FROM Student_MS_DB";
        try (Connection con = Config.getConnection(); 
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery() ) {

                while(rs.next()){
                    Students student = new Students(rs.getInt("id"), rs.getString("FullName"),rs.getInt("age") ,rs.getString("Email"), rs.getString("Department"), rs.getString("Grades"));
                    students.add(student);
                }
            
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("\n"+e.getStackTrace()+"\n");
        }

        return students;
    }
}

package com.Students.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.Students.config.Config;
import com.Students.model.*;

public class RetriveDAO {
    public static List<Students> Retrive(Object st) throws SQLException{
        List<Students> list = new ArrayList<Students>();
        // If user want to retrive by ID 
        if (st instanceof Integer i) {
            String sql = "SELECT * FROM Student_MS_DB WHERE id = ?";
            try (final Connection con = Config.getConnection();
                    final PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, i);
                    final ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        list.add( new Students(rs.getInt("id"), rs.getString("FullName"), rs.getInt("age"), rs.getString("Email"), rs.getString("Department"), rs.getString("Grades")));
                    }
                    rs.close();
            } catch (SQLException e) {
                // TODO: handle exception
                e.printStackTrace();
            }
        }else{  
            String sql1 = "SELECT * FROM Student_MS_DB WHERE FullName = ?";
            try(final Connection con = Config.getConnection();
            final PreparedStatement ps = con.prepareStatement(sql1)){
                String name = (String) st;
                ps.setString(1, name);
                final ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                //Students students = new Students(rs.getInt("id"), rs.getString("FullName"), rs.getInt("age"), rs.getString("Email"), rs.getString("Department"), rs.getString("Grades"));
                list.add( new Students(rs.getInt("id"), rs.getString("FullName"), rs.getInt("age"), rs.getString("Email"), rs.getString("Department"), rs.getString("Grades")));    
            }
            rs.close();
        } catch (SQLException e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }
        return list;
    }
}

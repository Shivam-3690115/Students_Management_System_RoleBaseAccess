package com.Students.dao;

import com.Students.config.Config;
import com.Students.model.Students;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertDAO {
    public static  boolean InertStudent(){
        Students st = Students.AddStudent();
        int row ;
        boolean result = false;
        String sql = "INSERT INTO Student_MS_DB(FullName,Email,Department,Grades,age) VALUES(?,?,?,?,?)";

        try (Connection con = Config.getConnection();
            PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)
    ) {
        ps.setString(1, st.getFullName());
        ps.setString(2, st.getEmail());
        ps.setString(3, st.getDepartment());
        ps.setString(4, st.getGrades());
        ps.setInt(5, st.getAge());

        row = ps.executeUpdate();
        result = row > 0;
        
    } catch (Exception e) {
        // TODO: handle exception
        e.printStackTrace();
    }
    return result;
    }
}

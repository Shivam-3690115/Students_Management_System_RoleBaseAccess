package com.Students.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.Students.model.Students;
import com.Students.config.Config;

public class DeleteDAO {
    public static void Delete(int st) throws SQLException{
        int rs = 0;
        String sql = "DELETE FROM Student_MS_DB WHERE id = ?";
        try (Connection con = Config.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, st);
                    rs = ps.executeUpdate();
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        System.out.println(rs+" Rows Affected!!!");
    }
}

package com.Students.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.Students.config.Config;
import com.Students.dao.UpdateDAO;

public class UpdateModel {
    static Scanner sc = new Scanner(System.in);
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
                AffectRow = UpdateDAO.UpdateName(id, name);
                System.out.println(AffectRow+" Rows Affected!!!");
                break;
            case 2:
                System.out.print(" Enter The Updated Age : ");
                int age = sc.nextInt();
                sc.nextLine();
                AffectRow = UpdateDAO.UpdateAge(id, age);
                System.out.println(AffectRow+" Rows Affected!!!");
                break;
            case 3:
                System.out.print(" Enter The Updated Email : ");
                String email = sc.nextLine();
                AffectRow = UpdateDAO.UpdateEmail(id, email);
                System.out.println(AffectRow+" Rows Affected!!!");
                break;
            case 4:
                System.out.print(" Enter The Updated Department : ");
                String department = sc.nextLine();
                AffectRow = UpdateDAO.UpdateDepartment(id, department);
                System.out.println(AffectRow+" Rows Affected!!!");
                break;
            case 5:
                System.out.print(" Enter The Updated Grade : ");
                String grade = sc.nextLine();
                AffectRow = UpdateDAO.UpdateGrade(id, grade);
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
    }

    
}

package com.Students.app;

import java.util.List;
import java.util.Scanner;

import com.Students.dao.DeleteDAO;
import com.Students.dao.InsertDAO;
import com.Students.dao.RetriveAllDAO;
import com.Students.dao.RetriveDAO;
import com.Students.dao.UpdateDAO;
import com.Students.model.UpdateModel;
import com.Students.model.RetriveModel;
import com.Students.model.Students;
import com.mysql.cj.x.protobuf.MysqlxCrud.Delete;

/**
 * Hello world!
 *
 */
public class App
{
    public static void main( String[] args ) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        int choise = 0;
        do {
            try {
            System.out.print("\n Enter The index Of Your Choise : \n 1. Add Student. \n 2. Get A Specific Student Info. \n 3. Get All Students Info. \n 4. Update Student. \n 5. Delete A Student.\n 6. Clear Terminal. \n 7. Exit Program.\n ->");
            choise = sc.nextInt();
            sc.nextLine();
            switch (choise) {
                case 1:
                    boolean result = InsertDAO.InertStudent();
                    System.out.println(result +"\n");
                    break;
                
                case 2:
                    RetriveModel.getStudent();
                    break;
            
                case 3:
                    List<Students> list = RetriveAllDAO.RetriveAll();
                    for (Students students : list) {
                        System.out.print("\n"+students.toString()+"\n");
                    }
                    break;
                
                case 4:
                    UpdateModel.UpdateStudent();
                    break;
                
                case 5:
                    System.out.print("\n Enter The Id To delete Students : ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    DeleteDAO.Delete(id);
                    break;
                
                case 6:
                    {try {
                        new ProcessBuilder("cmd","/c","cls").inheritIO().start().waitFor();
                    } catch (Exception e) {
                        // TODO: handle exception
                        System.out.println("Unable to clear terminal : "+e.getMessage());
                    }}continue;

                    
                case 7:
                    System.out.println("\nExiting The Program .");

                    break;
                
                default:
                    System.out.println("Invalid Input!!!");
                    break;
            }
            } catch (Exception e) {
                // TODO: handle exception
                sc.nextLine();
                e.printStackTrace();
            }
        } while (choise != 7);
    }
}
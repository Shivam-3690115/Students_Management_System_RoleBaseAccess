package com.Students.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.Students.dao.RetriveDAO;;

public class RetriveModel {
    static Scanner sc = new Scanner(System.in);
    public static void getStudent() throws Exception{
        List<Students> list = new ArrayList<>();
        System.out.print("\n Enter 1 If Want To Search By ID. \n Enter 2 If Want to Search By Name. \n -> ");
        int choise = sc.nextInt();
        sc.nextLine();
        switch (choise) {
            case 1:
                System.out.print("\nEnter The ID : ");
                int id = sc.nextInt();
                sc.nextLine();
                list = RetriveDAO.Retrive(id);
                break;
            case 2:
                System.out.print("\nEnter The Name : ");
                String name = sc.nextLine();
                //sc.nextLine();
                list =  RetriveDAO.Retrive(name);
                break;
        
            default:
                System.out.println("\n Invalid Input!!!");
                break;
        }
        for (Students students : list) {
            System.out.print("\n"+students.toString()+"\n");
        }
    }

}

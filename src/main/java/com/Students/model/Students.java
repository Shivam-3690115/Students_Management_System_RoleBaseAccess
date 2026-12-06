package com.Students.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Students {
    static Scanner sc = new Scanner(System.in);
    private String FullName , Email , Department , Grades;
    int id = 0,age;

    public Students(int id,String FullName ,int age,String Email ,String Department ,String Grades){
        this.id=id;
        this.FullName=FullName;
        this.age=age;
        this.Email=Email;
        this.Department=Department;
        this.Grades=Grades;
    }

    public int getID(){
        return id;
    }

    public String getFullName(){
        return FullName;
    }

    public int getAge(){
        return age;
    }

    public String getEmail(){
        return Email;
    }

    public String getDepartment(){
        return Department;
    }

    public String getGrades(){
        return Grades;
    }

    public static Students AddStudent(){
        int id = 0;
        System.out.print("Enter The Name : ");
        String name = sc.nextLine();
        System.out.print("Enter The Age : ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter The Email : ");
        String Email = sc.nextLine();
        System.out.print("Enter The Department : ");
        String Department = sc.nextLine();
        System.out.print("Enter The Grade : ");
        String Grade = sc.nextLine();

        return new Students(id, name, age, Email, Department, Grade);
    }

    public static Object UpdateStudent(){
        String sql ="";
        System.out.print("\n Enter The Index Number To Update The Value : \n 1. Name. \n 2. Age. \n 3. Email. \n 4. Department.\n 5. Grade. \n->");
        int i = sc.nextInt();
        sc.nextLine();
        String Value = "";
        switch (i) {
            case 1:
                System.out.print("Enter The Name To change : ");
                Value = sc.nextLine();
                break;
            case 2:
                System.out.print("Enter The Age To Change : ");
                Value = sc.nextLine();
                break;
            case 3:
                System.out.print("Enter The Email To Update : ");
                Value = sc.next();
                break;
            case 4:
                System.out.print("Enter The Department To Update : ");
                Value = sc.nextLine();
                break;
            case 5 :
                System.out.print("Enter The Grade To Change : ");
                Value = sc.next();
                break;
            default:
                System.out.println("\nInvalid Input!!!");
                break;
        }
        
        
        return new ArrayObj(sql, Value);
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return "\nID : "+id+
                "\nFull Name : "+FullName+
                "\nAge : "+age+
                "\nEmail : "+Email+
                "\nDepartment : "+Department+
                "\nGrades : "+Grades+"\n";
    }
}
class ArrayObj{
    static String sql = "";
    static String Value = "";
    ArrayObj(String sql,String Value){
        this.sql=sql;
        this.Value=Value;
    }

    public static String getSQL() {return sql;}
    public static String getValue(){return Value;}
}


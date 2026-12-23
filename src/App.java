import java.util.Scanner;

import java.sql.*;



public class App{

    public static void main(String[] args) {
        
try {
 Connection con = DBConnection.getConnection();

    Statement stmt = con.createStatement();

    
    stmt.execute("""
        CREATE TABLE IF NOT EXISTS students (
            student_id INT AUTO_INCREMENT PRIMARY KEY,
            name VARCHAR(100) NOT NULL,
            class VARCHAR(20),
            section VARCHAR(10),
            mobile VARCHAR(15),
            blood_group VARCHAR(5),
            address VARCHAR(255)
        );
        """);
    }

    catch (Exception e){
        System.out.println(e);
    }

    System.out.println("Student table is ready!");
        
        System.out.println("====================================================");
        System.out.println("      WELCOME TO STUDENT MANAGEMENT SYSTEM          ");
        System.out.println("====================================================");
        System.out.println("Version 0.01                 *An App By Dev Niraj KP");
    
        String uname = "ItsDev";
        String password = "ABC";

        Scanner sc = new Scanner(System.in);

        System.out.print("Please Enter Your User Name::  ");
        String un = sc.nextLine();

        System.out.print("Please Enter Your Password::  ");
        String up = sc.nextLine();

        if (un.equals(uname) && up.equals(password)){
            System.out.println("Welcome To The Dashboard : "+ uname);
        System.out.println("\nOption 1:: Add Student");
        System.out.println("\nOption 2:: Edit Student Details");
        System.out.println("\nOption 3:: Remove Student");
        System.out.println("\nOption 4:: Add Class");
        System.out.println("\nOption 5:: Edit Class");
        System.out.println("\nOption 6:: Remove Class");
        System.out.println("\nOption 7:: Add Section");
        System.out.println("\nOption 8:: Edit Section");
        System.out.println("\nOption 9:: Remove Section");
        System.out.println("\nOption 10:: Log Out");

        System.out.print("Enter your option ::: >>>  ");
        int opt = sc.nextInt();
        sc.nextLine();

        switch (opt) {
            case 1:
                while (true){
                System.out.print("Enter The Class:: ");
                String cLass = sc.nextLine();
                System.out.print("Enter The Section :: ");
                String section = sc.nextLine();

                // if (some condition){
                        Student std = new Student();
                        std.setClassSection(cLass, section);

                        System.out.print("Enter the Name::  ");
                        String name = sc.nextLine();

                        System.out.print("Enter the Mobile No.::  ");
                        String mob = sc.nextLine();
                        

                        System.out.print("Enter the Blood Group::  ");
                        String bg = sc.nextLine();

                        System.out.print("Enter the Address::  ");
                        String add = sc.nextLine();

                        std.setNameMobbGAd(name,mob,bg,add);
                        System.out.println("Student Added Successfully!! ");
                //}

                //else {

                    // System.out.println("The entered Class - Section Combination Doesnot Exist !!");
                //}

                System.out.println("Enter 1 to enter another .. ");

                int u = sc.nextInt();
                sc.nextLine();

                if (u != 1){
                    break;
                }



                }

                break;
                
            case 2:
                
                break;
            case 3:
                
                break;
            case 4:
                
                break;
            case 5:
                
                break;
            case 6:
                
                break;
            case 7:
                
                break;
            case 8:
                
                break;
            case 9:
                
                break;
            case 10:
                
                break;
        
            default:
                break;
        }


        }
        else{
            System.out.println("Invalid User ID or Password!!!");;
        }
    }
}

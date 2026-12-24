import java.util.Scanner;

import java.sql.*;



public class App{

public static int getclass_id(String c, String s){
    String clidq = "SELECT class_id FROM classes WHERE class_name = ? AND section_name = ?";

    try{
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(clidq);

        ps.setString(1, c);
        ps.setString(2, s);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
    int class_id = rs.getInt("class_id");

       return class_id;

           }


    }

    catch (SQLException e){
        System.out.println("Something Went Wrong !!! "+ e);;
    }

    return -1;
}
public static boolean classSectionExists(String class_name, String section_name) {
        

        int cID = getclass_id(class_name, section_name);

        if (cID != -1){

            return true;

    }
    return false;
    

}

public static boolean addclass_name(String class_name, String section_name) {

    String sql = "INSERT INTO classes (class_name, section_name) VALUES (?, ?)";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {
        ps.setString(1, class_name);
        ps.setString(2, section_name);

        int rows = ps.executeUpdate();

        return rows > 0;
    }
    catch (SQLException e) {
        System.out.println("Unable to add class: " + e.getMessage());
        return false;
    }
}


public static boolean addStudent(String name, String class_name, String Section,
                                 String mobile, String bloodGroup, String address) {
    
    
    String sql = """
        INSERT INTO students
        (name, class_id, mobile, blood_group, address)
        VALUES (?, ?, ?, ?, ?)
        """;

    int class_id = getclass_id(class_name, Section);                                

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {
        ps.setString(1, name);
        ps.setInt(2, class_id);
        ps.setString(3, mobile);
        ps.setString(4, bloodGroup);
        ps.setString(5, address);

        return ps.executeUpdate() > 0;
    }
    catch (SQLException e) {
        System.out.println("Unable to add student: " + e.getMessage());
        return false;
    }
}

public static boolean editclass_name(String oldclass_name, String oldSection,
                                String newclass_name, String newSection) {

    String sql = """
        UPDATE classes
        SET class_name = ?, section_name = ?
        WHERE class_name = ? AND section_name = ?
        """;

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {
        ps.setString(1, newclass_name);
        ps.setString(2, newSection);
        ps.setString(3, oldclass_name);
        ps.setString(4, oldSection);

        return ps.executeUpdate() > 0;
    }
    catch (SQLException e) {
        System.out.println("Unable to edit class: " + e.getMessage());
        return false;
    }
}

public static boolean removeclass_name(String class_name, String section_name) {

    String sql = "DELETE FROM classes WHERE class_name = ? AND section_name = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {
        ps.setString(1, class_name);
        ps.setString(2, section_name);

        return ps.executeUpdate() > 0;
    }
    catch (SQLException e) {
        System.out.println("Unable to remove class: " + e.getMessage());
        return false;
    }
}

public static boolean removeStudent(int studentId) {

    String sql = "DELETE FROM students WHERE student_id = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {
        ps.setInt(1, studentId);

        return ps.executeUpdate() > 0;
    }
    catch (SQLException e) {
        System.out.println("Unable to remove student: " + e.getMessage());
        return false;
    }
}

public static boolean updateStudent(int studentId, String name,
        String class_name, String section_name, String mobile,
        String bloodGroup, String address) {
    if (getclass_id(class_name, section_name) == -1) {
    System.out.println("Invalid class-section combination!");
    return false;
}
    String sql = """
        UPDATE students
        SET name = ?, class_id = ?,
            mobile = ?, blood_group = ?, address = ?
        WHERE student_id = ?
        """;
        int class_id = getclass_id(class_name, section_name);

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)
    ) {
        ps.setString(1, name);
        ps.setInt(2, class_id);
        ps.setString(3, mobile);
        ps.setString(4, bloodGroup);
        ps.setString(5, address);
        ps.setInt(6, studentId);

        return ps.executeUpdate() > 0;
    }
    catch (SQLException e) {
        System.out.println("Unable to update student: " + e.getMessage());
        return false;
    }
}
    public static void main(String[] args) {
        
try {
 Connection con = DBConnection.getConnection();

    Statement stmt = con.createStatement();

    stmt.execute("""
        CREATE TABLE IF NOT EXISTS classes (
    class_id INT AUTO_INCREMENT PRIMARY KEY,
    class_name VARCHAR(50) NOT NULL,
    section_name VARCHAR(10) NOT NULL,
    UNIQUE (class_name, section_name)
);
        """);

    stmt.execute("""
        CREATE TABLE IF NOT EXISTS students (
            student_id INT AUTO_INCREMENT PRIMARY KEY,
            name VARCHAR(100) NOT NULL,
            class_id INT,
            mobile VARCHAR(15),
            blood_group VARCHAR(5),
            address VARCHAR(255),
            FOREIGN KEY (class_id) REFERENCES classes(class_id)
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
        System.out.println("Version 0.02                 *An App By Dev Niraj KP");
    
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
        System.out.println("\nOption 4:: Add class_name");
        System.out.println("\nOption 5:: Edit class_name");
        System.out.println("\nOption 6:: Remove class_name");
        System.out.println("\nOption 7:: Add Section");
        System.out.println("\nOption 8:: Edit Section");
        System.out.println("\nOption 9:: Remove Section");
        System.out.println("\nOption 10:: Log Out");

        System.out.print("Enter your option ::: >>>  ");
        int opt = sc.nextInt();
        sc.nextLine();

        switch (opt) {
            
case 1: {
    while (true) {

        System.out.print("Enter The class_name:: ");
        String cLass = sc.nextLine();

        System.out.print("Enter The Section:: ");
        String section_name = sc.nextLine();

        // Check whether the class-section_name combination exists
        if (!classSectionExists(cLass, section_name)) {
            System.out.println("The entered class_name - Section Combination Does Not Exist!!");
            System.out.println("Please enter a valid combination.");
            continue;
        }

        System.out.print("Enter the Name:: ");
        String name = sc.nextLine();

        System.out.print("Enter the Mobile No.:: ");
        String mob = sc.nextLine();

        System.out.print("Enter the Blood Group:: ");
        String bg = sc.nextLine();

        System.out.print("Enter the Address:: ");
        String add = sc.nextLine();

        // Save student details in the database
        if (addStudent(name, cLass, section_name, mob, bg, add)) {
            System.out.println("Student Added Successfully!!");
        } else {
            System.out.println("Failed to Add Student!!");
        }

        System.out.println("\nEnter 1 to add another student, or any other number to exit:");

        int u = sc.nextInt();
        sc.nextLine();

        if (u != 1) {
            break;
        }
    }

    break;
}


                
case 2: {
    System.out.print("Enter Student ID: ");
    int studentId = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter New Name: ");
    String name = sc.nextLine();

    System.out.print("Enter New class_name: ");
    String class_name = sc.nextLine();

    System.out.print("Enter New Section: ");
    String section_name = sc.nextLine();

    System.out.print("Enter New Mobile Number: ");
    String mobile = sc.nextLine();

    System.out.print("Enter New Blood Group: ");
    String bloodGroup = sc.nextLine();

    System.out.print("Enter New Address: ");
    String address = sc.nextLine();

    if (updateStudent(studentId, name, class_name, section_name,
                      mobile, bloodGroup, address)) {
        System.out.println("Student details updated successfully!");
    } else {
        System.out.println("Failed to update student details!");
    }

    break;
}
            case 3: {
    System.out.print("Enter Student ID to Remove: ");
    int studentId = sc.nextInt();
    sc.nextLine();

    System.out.print("Are you sure you want to delete this student? (Y/N): ");
    String confirmation = sc.nextLine();

    if (confirmation.equalsIgnoreCase("Y")) {
        if (removeStudent(studentId)) {
            System.out.println("Student removed successfully!");
        } else {
            System.out.println("Failed to remove student!");
            System.out.println("Check whether the Student ID exists.");
        }
    } else {
        System.out.println("Deletion cancelled.");
    }

    break;
}
            case 4:

    System.out.print("Enter class_name Name: ");
    String class_name = sc.nextLine();

    System.out.print("Enter Section: ");
    String section_name = sc.nextLine();

    if (addclass_name(class_name, section_name)) {
        System.out.println("class_name and Section added successfully!");
    } else {
        System.out.println("Failed to add class_name and Section!");
        System.out.println("It may already exist.");
    }

                break;

            case 5:
    System.out.print("Enter Old class_name Name: ");
    String oldclass_name = sc.nextLine();

    System.out.print("Enter Old Section: ");
    String oldSection = sc.nextLine();

    System.out.print("Enter New class_name Name: ");
    String newclass_name = sc.nextLine();

    System.out.print("Enter New Section: ");
    String newSection = sc.nextLine();

    if (editclass_name(oldclass_name, oldSection, newclass_name, newSection)) {
        System.out.println("class_name and Section updated successfully!");
    } else {
        System.out.println("Failed to update class_name and Section!");
        System.out.println("Check the old combination or duplicate entries.");
    }

    break;

            case 6:{
    System.out.print("Enter class_name Name to Remove: ");
    String classsName = sc.nextLine();

    System.out.print("Enter Section to Remove: ");
    String secttion = sc.nextLine();

    if (removeclass_name(classsName, secttion)) {
        System.out.println("class_name and Section removed successfully!");
    } else {
        System.out.println("Failed to remove class_name and Section!");
        System.out.println("Check whether the combination exists.");
    }

    break;}
            case 7: {
    System.out.print("Enter class_name Name: ");
    String section_nameclass_name = sc.nextLine();

    System.out.print("Enter Section Name: ");
    String section_nameToAdd = sc.nextLine();

    if (addclass_name(section_nameclass_name, section_nameToAdd)) {
        System.out.println("Section added successfully!");
    } else {
        System.out.println("Failed to add Section!");
    }

    break;
}
            case 8: {
    System.out.print("Enter class_name Name: ");
    String section_nameclass_name = sc.nextLine();

    System.out.print("Enter Old Section: ");
    String olddSection = sc.nextLine();

    System.out.print("Enter New Section: ");
    String updatedSection = sc.nextLine();

    if (editclass_name(section_nameclass_name, olddSection,
                  section_nameclass_name, updatedSection)) {
        System.out.println("Section updated successfully!");
    } else {
        System.out.println("Failed to update Section!");
        System.out.println("Check the existing combination or duplicate entries.");
    }

    break;
}
            case 9: {
    System.out.print("Enter class_name Name: ");
    String section_nameclass_name = sc.nextLine();

    System.out.print("Enter Section to Remove: ");
    String section_nameToRemove = sc.nextLine();

    if (removeclass_name(section_nameclass_name, section_nameToRemove)) {
        System.out.println("Section removed successfully!");
    } else {
        System.out.println("Failed to remove Section!");
        System.out.println("Check whether the combination exists.");
    }

    break;
}
            case 10:
                
                break;
        
            default:
                break;
        }


        }
        else{
            System.out.println("Invalid User ID or Password!!!");
        }
    }
}

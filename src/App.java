
import java.util.Scanner;
import java.sql.*;

public class App {

    public static void printStudentDetails(int id) {
        String query = """
            SELECT
                s.name,
                c.class_name,
                c.section_name,
                s.mobile,
                s.address
            FROM students s
            INNER JOIN classes c
                ON s.class_id = c.class_id
            WHERE s.student_id = ?;
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("\n========== STUDENT DETAILS ==========");
                    System.out.println("Name    : " + rs.getString("name"));
                    System.out.println("Class   : " + rs.getString("class_name"));
                    System.out.println("Section : " + rs.getString("section_name"));
                    System.out.println("Mobile  : " + rs.getString("mobile"));
                    System.out.println("Address : " + rs.getString("address"));
                    System.out.println("=====================================");
                } else {
                    System.out.println("No student found with ID: " + id);
                }
            }

        } catch (SQLException e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }
    }

    public static int getclass_id(String className, String sectionName) {
        String sql = "SELECT class_id FROM classes WHERE class_name = ? AND section_name = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, className);
            ps.setString(2, sectionName);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("class_id");
                }
            }

        } catch (SQLException e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }

        return -1;
    }

    public static boolean classSectionExists(String className, String sectionName) {
        return getclass_id(className, sectionName) != -1;
    }

    public static boolean addclass_name(String className, String sectionName) {
        String sql = "INSERT INTO classes (class_name, section_name) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, className);
            ps.setString(2, sectionName);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Unable to add class-section: " + e.getMessage());
            return false;
        }
    }

    public static boolean addStudent(String name, String className, String sectionName,
                                     String mobile, String bloodGroup, String address) {

        String sql = "INSERT INTO students (name, class_id, mobile, blood_group, address) VALUES (?, ?, ?, ?, ?)";

        int classId = getclass_id(className, sectionName);

        if (classId == -1) {
            System.out.println("Invalid class-section combination!");
            return false;
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, classId);
            ps.setString(3, mobile);
            ps.setString(4, bloodGroup);
            ps.setString(5, address);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Unable to add student: " + e.getMessage());
            return false;
        }
    }

    public static boolean editclass_name(String oldClassName, String oldSection,
                                         String newClassName, String newSection) {

        String sql = "UPDATE classes SET class_name = ?, section_name = ? WHERE class_name = ? AND section_name = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newClassName);
            ps.setString(2, newSection);
            ps.setString(3, oldClassName);
            ps.setString(4, oldSection);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Unable to edit class-section: " + e.getMessage());
            return false;
        }
    }

    public static boolean removeclass_name(String className, String sectionName) {
        String sql = "DELETE FROM classes WHERE class_name = ? AND section_name = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, className);
            ps.setString(2, sectionName);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Unable to remove class-section: " + e.getMessage());
            return false;
        }
    }

    public static boolean removeStudent(int studentId) {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Unable to remove student: " + e.getMessage());
            return false;
        }
    }

    public static boolean updateStudent(int studentId, String name,
                                        String className, String sectionName,
                                        String mobile, String bloodGroup, String address) {

        int classId = getclass_id(className, sectionName);

        if (classId == -1) {
            System.out.println("Invalid class-section combination!");
            return false;
        }

        String sql = "UPDATE students SET name = ?, class_id = ?, mobile = ?, blood_group = ?, address = ? WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, classId);
            ps.setString(3, mobile);
            ps.setString(4, bloodGroup);
            ps.setString(5, address);
            ps.setInt(6, studentId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Unable to update student: " + e.getMessage());
            return false;
        }
    }

    private static boolean askToRepeat(Scanner sc, String operation) {
        System.out.print("\nEnter 1 to " + operation +
                " again, or any other number to return to the dashboard: ");

        int choice = sc.nextInt();
        sc.nextLine();

        return choice == 1;
    }

    private static void showDashboard() {
        System.out.println("\n========== STUDENT MANAGEMENT DASHBOARD ==========");
        System.out.println("1. Add Student");
        System.out.println("2. Edit Student Details");
        System.out.println("3. Remove Student");
        System.out.println("4. Add Class-Section");
        System.out.println("5. Edit Class-Section");
        System.out.println("6. Remove Class-Section");
        System.out.println("7. Add Section");
        System.out.println("8. Edit Section");
        System.out.println("9. Remove Section");
        System.out.println("10. View Student Details");
        System.out.println("11. View Class Details");
        System.out.println("12. View Class-Section Details");
        System.out.println("13. Log Out");
    }

    public static void printClassDetails(String c) {

        String query = """
            SELECT
                s.student_id,
                s.name,
                c.section_name,
                s.mobile,
                s.blood_group,
                s.address
            FROM students s
            INNER JOIN classes c
                ON s.class_id = c.class_id
            WHERE c.class_name = ?;
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, c);

            try (ResultSet rs = ps.executeQuery()) {

                int count = 0;

                System.out.println("\n========== CLASS REPORT: " + c + " ==========");

                System.out.printf("%-5s %-18s %-10s %-15s %-12s %-25s%n",
                        "ID", "NAME", "SECTION", "MOBILE",
                        "BLOOD GROUP", "ADDRESS");

                System.out.println("------------------------------------------------------------------------------------------");

                while (rs.next()) {
                    count++;

                    System.out.printf("%-5d %-18s %-10s %-15s %-12s %-25s%n",
                            rs.getInt("student_id"),
                            rs.getString("name"),
                            rs.getString("section_name"),
                            rs.getString("mobile"),
                            rs.getString("blood_group"),
                            rs.getString("address"));
                }

                System.out.println("------------------------------------------------------------------------------------------");

                if (count == 0) {
                    System.out.println("No students found in this class.");
                } else {
                    System.out.println("Total Students: " + count);
                }
            }

        } catch (SQLException e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }
    }

    public static void printClassDetails(String c, String s) {

        String query = """
            SELECT
                s.student_id,
                s.name,
                s.mobile,
                s.blood_group,
                s.address
            FROM students s
            INNER JOIN classes c
                ON s.class_id = c.class_id
            WHERE c.class_name = ? AND c.section_name = ?;
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, c);
            ps.setString(2, s);

            try (ResultSet rs = ps.executeQuery()) {

                int count = 0;

                System.out.println("\n======================= CLASS REPORT =======================");
                System.out.println("Class   : " + c);
                System.out.println("Section : " + s);
                System.out.println("==============================================================");

                System.out.printf("%-5s %-18s %-15s %-12s %-25s%n",
                        "ID", "NAME", "MOBILE", "BLOOD GROUP", "ADDRESS");

                System.out.println("--------------------------------------------------------------");

                while (rs.next()) {
                    count++;

                    System.out.printf("%-5d %-18s %-15s %-12s %-25s%n",
                            rs.getInt("student_id"),
                            rs.getString("name"),
                            rs.getString("mobile"),
                            rs.getString("blood_group"),
                            rs.getString("address"));
                }

                System.out.println("--------------------------------------------------------------");

                if (count == 0) {
                    System.out.println("No students found in this class-section.");
                } else {
                    System.out.println("Total Students: " + count);
                }

                System.out.println("==============================================================");
            }

        } catch (SQLException e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement()) {

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS classes (
                    class_id INT AUTO_INCREMENT PRIMARY KEY,
                    class_name VARCHAR(50) NOT NULL,
                    section_name VARCHAR(10) NOT NULL,
                    UNIQUE (class_name, section_name)
                )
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
                )
                """);

        } catch (SQLException e) {
            System.out.println("Database initialization failed: " + e.getMessage());
            return;
        }

        System.out.println("====================================================");
        System.out.println("      WELCOME TO STUDENT MANAGEMENT SYSTEM          ");
        System.out.println("====================================================");
        System.out.println("Version 0.05                 *An App By Dev Niraj KP");

        String username = "ItsDev";
        String password = "ABC";

        Scanner sc = new Scanner(System.in);
        boolean applicationRunning = true;

        while (applicationRunning) {

            System.out.print("\nPlease enter your username: ");
            String enteredUsername = sc.nextLine();

            System.out.print("Please enter your password: ");
            String enteredPassword = sc.nextLine();

            if (!enteredUsername.equals(username) || !enteredPassword.equals(password)) {

                System.out.println("Invalid User ID or Password!");

                System.out.print("Enter 1 to retry, or any other number to exit: ");

                int retry = sc.nextInt();
                sc.nextLine();

                if (retry != 1) {
                    applicationRunning = false;
                }

                continue;
            }

            System.out.println("\nWelcome to the dashboard, " + username + "!");

            boolean loggedIn = true;

            while (loggedIn) {

                showDashboard();

                System.out.print("Enter your option: ");

                int option = sc.nextInt();
                sc.nextLine();

                switch (option) {

                    case 1 -> {
                        boolean repeat;

                        do {
                            System.out.print("Enter class name: ");
                            String className = sc.nextLine();

                            System.out.print("Enter section: ");
                            String sectionName = sc.nextLine();

                            if (!classSectionExists(className, sectionName)) {
                                System.out.println("The entered class-section combination does not exist!");
                            } else {

                                System.out.print("Enter student name: ");
                                String name = sc.nextLine();

                                System.out.print("Enter mobile number: ");
                                String mobile = sc.nextLine();

                                System.out.print("Enter blood group: ");
                                String bloodGroup = sc.nextLine();

                                System.out.print("Enter address: ");
                                String address = sc.nextLine();

                                if (addStudent(name, className, sectionName,
                                        mobile, bloodGroup, address)) {
                                    System.out.println("Student added successfully!");
                                } else {
                                    System.out.println("Failed to add student!");
                                }
                            }

                            repeat = askToRepeat(sc, "add another student");

                        } while (repeat);
                    }

                    case 2 -> {
                        boolean repeat;

                        do {
                            System.out.print("Enter student ID: ");
                            int studentId = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter new name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter new class name: ");
                            String className = sc.nextLine();

                            System.out.print("Enter new section: ");
                            String sectionName = sc.nextLine();

                            System.out.print("Enter new mobile number: ");
                            String mobile = sc.nextLine();

                            System.out.print("Enter new blood group: ");
                            String bloodGroup = sc.nextLine();

                            System.out.print("Enter new address: ");
                            String address = sc.nextLine();

                            if (updateStudent(studentId, name, className, sectionName,
                                    mobile, bloodGroup, address)) {
                                System.out.println("Student details updated successfully!");
                            } else {
                                System.out.println("Failed to update student details!");
                            }

                            repeat = askToRepeat(sc, "edit another student");

                        } while (repeat);
                    }

                    case 3 -> {
                        boolean repeat;

                        do {
                            System.out.print("Enter student ID to remove: ");
                            int studentId = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Are you sure you want to delete this student? (Y/N): ");
                            String confirmation = sc.nextLine();

                            if (confirmation.equalsIgnoreCase("Y")) {

                                if (removeStudent(studentId)) {
                                    System.out.println("Student removed successfully!");
                                } else {
                                    System.out.println("Failed to remove student. Check the student ID.");
                                }

                            } else {
                                System.out.println("Deletion cancelled.");
                            }

                            repeat = askToRepeat(sc, "remove another student");

                        } while (repeat);
                    }

                    case 4 -> {
                        boolean repeat;

                        do {
                            System.out.print("Enter class name: ");
                            String className = sc.nextLine();

                            System.out.print("Enter section: ");
                            String sectionName = sc.nextLine();

                            if (addclass_name(className, sectionName)) {
                                System.out.println("Class-section added successfully!");
                            } else {
                                System.out.println("Failed to add class-section. It may already exist.");
                            }

                            repeat = askToRepeat(sc, "add another class-section");

                        } while (repeat);
                    }

                    case 5 -> {
                        boolean repeat;

                        do {
                            System.out.print("Enter old class name: ");
                            String oldClassName = sc.nextLine();

                            System.out.print("Enter old section: ");
                            String oldSection = sc.nextLine();

                            System.out.print("Enter new class name: ");
                            String newClassName = sc.nextLine();

                            System.out.print("Enter new section: ");
                            String newSection = sc.nextLine();

                            if (editclass_name(oldClassName, oldSection,
                                    newClassName, newSection)) {
                                System.out.println("Class-section updated successfully!");
                            } else {
                                System.out.println("Failed to update class-section. Check the old combination or duplicate entries.");
                            }

                            repeat = askToRepeat(sc, "edit another class-section");

                        } while (repeat);
                    }

                    case 6 -> {
                        boolean repeat;

                        do {
                            System.out.print("Enter class name to remove: ");
                            String className = sc.nextLine();

                            System.out.print("Enter section to remove: ");
                            String sectionName = sc.nextLine();

                            if (removeclass_name(className, sectionName)) {
                                System.out.println("Class-section removed successfully!");
                            } else {
                                System.out.println("Failed to remove class-section. It may not exist or may still have students assigned.");
                            }

                            repeat = askToRepeat(sc, "remove another class-section");

                        } while (repeat);
                    }

                    case 7 -> {
                        boolean repeat;

                        do {
                            System.out.print("Enter class name: ");
                            String className = sc.nextLine();

                            System.out.print("Enter section name to add: ");
                            String sectionName = sc.nextLine();

                            if (addclass_name(className, sectionName)) {
                                System.out.println("Section added successfully!");
                            } else {
                                System.out.println("Failed to add section. The class-section may already exist.");
                            }

                            repeat = askToRepeat(sc, "add another section");

                        } while (repeat);
                    }

                    case 8 -> {
                        boolean repeat;

                        do {
                            System.out.print("Enter class name: ");
                            String className = sc.nextLine();

                            System.out.print("Enter old section: ");
                            String oldSection = sc.nextLine();

                            System.out.print("Enter new section: ");
                            String newSection = sc.nextLine();

                            if (editclass_name(className, oldSection,
                                    className, newSection)) {
                                System.out.println("Section updated successfully!");
                            } else {
                                System.out.println("Failed to update section. Check the existing combination or duplicate entries.");
                            }

                            repeat = askToRepeat(sc, "edit another section");

                        } while (repeat);
                    }

                    case 9 -> {
                        boolean repeat;

                        do {
                            System.out.print("Enter class name: ");
                            String className = sc.nextLine();

                            System.out.print("Enter section to remove: ");
                            String sectionName = sc.nextLine();

                            if (removeclass_name(className, sectionName)) {
                                System.out.println("Section removed successfully!");
                            } else {
                                System.out.println("Failed to remove section. Check whether the combination exists.");
                            }

                            repeat = askToRepeat(sc, "remove another section");

                        } while (repeat);
                    }

                    case 10 -> {
                        boolean repeat;

                        do {
                            System.out.print("Enter Student ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            printStudentDetails(id);

                            repeat = askToRepeat(sc, "view the details of student");

                        } while (repeat);
                    }

                    case 11 -> {
                        boolean repeat;

                        do {
                            System.out.print("Class: ");
                            String c = sc.nextLine();

                            printClassDetails(c);

                            repeat = askToRepeat(sc, "view the details of class");

                        } while (repeat);
                    }

                    case 12 -> {
                        boolean repeat;

                        do {
                            System.out.print("Class: ");
                            String c = sc.nextLine();

                            System.out.print("Section: ");
                            String s = sc.nextLine();

                            printClassDetails(c, s);

                            repeat = askToRepeat(sc, "view the details of class-section");

                        } while (repeat);
                    }

                    case 13 -> {
                        loggedIn = false;
                        System.out.println("You have been logged out.");
                    }

                    default -> System.out.println(
                            "Invalid option. Please select an option from 1 to 13.");
                }
            }
        }

        System.out.println("Thank you for using the Student Management System!");
        sc.close();
    }
}

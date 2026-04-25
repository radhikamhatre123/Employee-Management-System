package test;

import java.sql.*;
import java.util.Scanner;

public class emp {

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/company",
                    "root",
                    "data"
            );

            int choice;

            while (true) {
                System.out.println("\n1. Insert Employee");
                System.out.println("2. Display Employee");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1: insertEmployee(sc); break;
                    case 2: displayEmployee(); break;
                    case 3: updateEmployee(sc); break;
                    case 4: deleteEmployee(sc); break;
                    case 5: System.exit(0);
                    default: System.out.println("Invalid Choice");
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void insertEmployee(Scanner sc) throws Exception {
        System.out.print("Enter Employee ID: ");
        int eid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Salary: ");
        double sal = sc.nextDouble();

        String sql = "INSERT INTO emp (eid, name, dept, sal) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, eid);
        ps.setString(2, name);
        ps.setString(3, dept);
        ps.setDouble(4, sal);

        ps.executeUpdate();
        System.out.println("Record Inserted Successfully");
    }


    static void updateEmployee(Scanner sc) throws Exception {
        System.out.print("Enter Employee ID to update: ");
        int eid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter New Salary: ");
        double sal = sc.nextDouble();

        String sql = "UPDATE emp SET dept=?, sal=? WHERE eid=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, dept);
        ps.setDouble(2, sal);
        ps.setInt(3, eid);

        ps.executeUpdate();
        System.out.println("Record Updated Successfully");
    }
    

  
    static void displayEmployee() throws Exception {

        String sql = "SELECT * FROM emp";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\nEID\tNAME\tDEPT\tSALARY");

        while (rs.next()) {
            System.out.println(
                rs.getInt(1) + "\t" +
                rs.getString(2) + "\t" +
                rs.getString(3) + "\t" +
                rs.getDouble(4)
            );
        }
    }

 // DELETE

    static void deleteEmployee(Scanner sc) throws Exception {

        System.out.print("Enter Employee ID to delete: ");
        int eid = sc.nextInt();

        String sql = "DELETE FROM emp WHERE eid=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, eid);

        ps.executeUpdate();

        System.out.println("Record Deleted Successfully");
    }
}

package sql;
import java.util.ArrayList;
import java.util.Scanner;

import java.sql.*;
import java.util.Scanner;

public class CMS {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Contact Management System ===");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    addContact(sc);
                    break;

                case 2:
                    viewContacts();
                    break;

                case 3:
                    searchContact(sc);
                    break;

                case 4:
                    updateContact(sc);
                    break;

                case 5:
                    deleteContact(sc);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    System.exit(0);
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }

   
    public static void addContact(Scanner sc) {
        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Phone: ");
            String phn = sc.nextLine();

            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO contacts VALUES (?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setString(3, phn);

            pst.executeUpdate();
            System.out.println("Contact Added!");

            con.close();

        } catch (Exception e) {
            System.out.println("Error");
            e.printStackTrace();
        }
    }

   
    public static void viewContacts() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM contacts";

            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            System.out.println("\n--- Contact List ---");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("phone")
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error viewing contacts!");
            e.printStackTrace();
        }
    }

   
    public static void searchContact(Scanner sc) {
        try {
            System.out.print("Enter Name to search: ");
            String name = sc.nextLine();

            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM contacts WHERE name=?";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                System.out.println("✅ Found: ID=" + rs.getInt("id") +
                                   ", Name=" + rs.getString("name") +
                                   ", Phone=" + rs.getString("phone"));
            } else {
                System.out.println("❌ Contact not found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error searching contact!");
            e.printStackTrace();
        }
    }

    
    public static void updateContact(Scanner sc) {
        try {
            System.out.print("Enter ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter new Name: ");
            String name = sc.nextLine();

            System.out.print("Enter new Phone: ");
            String phn = sc.nextLine();

            Connection con = DBConnection.getConnection();
            String sql = "UPDATE contacts SET name=?, phone=? WHERE id=?";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setString(2, phn);
            pst.setInt(3, id);

            int rows = pst.executeUpdate();

            if (rows > 0)
                System.out.println("Contact Updated!");
            else
                System.out.println("ID not found!");

            con.close();

        } catch (Exception e) {
            System.out.println("Error updating contact!");
            e.printStackTrace();
        }
    }

    
    public static void deleteContact(Scanner sc) {
        try {
            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();

            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM contacts WHERE id=?";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            int rows = pst.executeUpdate();

            if (rows > 0)
                System.out.println("Contact Deleted!");
            else
                System.out.println(" ID not found!");

            con.close();

        } catch (Exception e) {
            System.out.println("Error deleting contact!");
            e.printStackTrace();
        }
    }
}
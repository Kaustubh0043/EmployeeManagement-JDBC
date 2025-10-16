import java.sql.*;
import java.util.Scanner;

public class EmployeeManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/jdbc?useSSL=false&serverTimezone=UTC";
        String user = "root";         
        String pass = "Mummy@733";   

        Scanner sc = new Scanner(System.in);

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection conn = DriverManager.getConnection(url, user, pass);
            Statement stmt = conn.createStatement();

            while (true) {
                System.out.println("\n=== Employee Management ===");
                System.out.println("1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Delete Employee");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");

                int choice = Integer.parseInt(sc.nextLine());

                if (choice == 1) {
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter salary: ");
                    double salary = Double.parseDouble(sc.nextLine());

                    String sql = "INSERT INTO employees (name, salary) VALUES (?, ?)";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, name);
                    ps.setDouble(2, salary);
                    ps.executeUpdate();
                    System.out.println("Employee added!");

                } else if (choice == 2) {
                    ResultSet rs = stmt.executeQuery("SELECT * FROM employees");
                    System.out.println("\nID\tName\tSalary");
                    while (rs.next()) {
                        System.out.println(rs.getInt("id") + "\t" +
                                           rs.getString("name") + "\t" +
                                           rs.getDouble("salary"));
                    }

                } else if (choice == 3) {
                    System.out.print("Enter Employee ID to delete: ");
                    int id = Integer.parseInt(sc.nextLine());

                    String sql = "DELETE FROM employees WHERE id = ?";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setInt(1, id);
                    int rows = ps.executeUpdate();

                    if (rows > 0) System.out.println("Deleted successfully.");
                    else System.out.println("Employee not found.");

                } else if (choice == 4) {
                    System.out.println("Exiting...");
                    break;
                } else {
                    System.out.println("Invalid choice.");
                }
            }

            conn.close();
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error!");
            e.printStackTrace();
        }
    }
}

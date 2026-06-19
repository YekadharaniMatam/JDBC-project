import java.sql.*;
import java.util.Scanner;

public class conn2 {

    static String url = "jdbc:mysql://localhost:3306/mits";
    static String user = "root";
    static String pass = "Pavan@03";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee Salary");
            System.out.println("3. Display Employees");
            System.out.println("4. Delete Employee");
            System.out.println("5. Display Single Column");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    updateEmployee();
                    break;

                case 3:
                    displayEmployees();
                    break;

                case 4:
                    deleteEmployee();
                    break;

                case 5:
                    columnDetails();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    // ADD EMPLOYEE
    public static void addEmployee() {

        String sql =
                "INSERT INTO employee(id,name,jobrole,hiredate,salary) VALUES(?,?,?,?,?)";

        try (Connection conn =
                     DriverManager.getConnection(url, user, pass);
             PreparedStatement pst = conn.prepareStatement(sql)) {

            System.out.print("Enter ID: ");
            pst.setInt(1, sc.nextInt());

            System.out.print("Enter Name: ");
            pst.setString(2, sc.next());

            System.out.print("Enter Job Role: ");
            pst.setString(3, sc.next());

            System.out.print("Enter Hire Date (yyyy-mm-dd): ");
            pst.setDate(4, Date.valueOf(sc.next()));

            System.out.print("Enter Salary: ");
            pst.setDouble(5, sc.nextDouble());

            int rows = pst.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Added Successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE EMPLOYEE
    public static void updateEmployee() {

        String sql = "UPDATE employee SET salary=? WHERE id=?";

        try (Connection conn =
                     DriverManager.getConnection(url, user, pass);
             PreparedStatement pst = conn.prepareStatement(sql)) {

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            pst.setDouble(1, salary);
            pst.setInt(2, id);

            int rows = pst.executeUpdate();

            if (rows > 0)
                System.out.println("Updated Successfully");
            else
                System.out.println("Employee Not Found");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DISPLAY ALL EMPLOYEES
    public static void displayEmployees() {

        String sql = "SELECT * FROM employee";

        try (Connection conn =
                     DriverManager.getConnection(url, user, pass);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nID\tNAME\tJOBROLE\tHIREDATE\tSALARY");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getString("jobrole") + "\t" +
                        rs.getDate("hiredate") + "\t" +
                        rs.getDouble("salary"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE EMPLOYEE
    public static void deleteEmployee() {

        String sql = "DELETE FROM employee WHERE id=?";

        try (Connection conn =
                     DriverManager.getConnection(url, user, pass);
             PreparedStatement pst = conn.prepareStatement(sql)) {

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            pst.setInt(1, id);

            int rows = pst.executeUpdate();

            if (rows > 0)
                System.out.println("Deleted Successfully");
            else
                System.out.println("Employee Not Found");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DISPLAY PARTICULAR COLUMN
    public static void columnDetails() {

        try (Connection conn =
                     DriverManager.getConnection(url, user, pass);
             Statement st = conn.createStatement()) {

            System.out.println(
                    "Enter Column Name (id, name, jobrole, hiredate, salary): ");

            String colName = sc.next();

            String sql = "SELECT " + colName + " FROM employee";

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n" + colName.toUpperCase());

            while (rs.next()) {
                System.out.println(rs.getString(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
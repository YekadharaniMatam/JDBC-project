//for creating the connection 
import java.sql.*;
import java.util.Scanner;
public class dynamic{
    public static void main(String[] args) throws SQLException {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter ID");
        int id=sc.nextInt();
        System.out.println("enter name");
        String name=sc.next();
        String url="jdbc:mysql://localhost:3306/mits";
        String user="root";
        String pass="Pavan@03";
        try(Connection conn =DriverManager.getConnection(url, user, pass))
        {
            //System.out.println("connection builded successfully");
            Statement smt=conn.createStatement();
            int s=smt.executeUpdate("insert into student values(" + id + ",'" + name + "')");
            
        }
        catch(SQLException e)
        {
            e.printStackTrace();

        }
    }
}
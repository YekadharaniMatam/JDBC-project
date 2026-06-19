import java.sql.SQLException;

public class Display {
    public static void main(String[] args)  throws SQLException{
        String url="jdbc:mysql://localhost:3306/mits";
        try(Connection conn =DriverManager.getConnection(url, "root", "Pavan@03"))
        {
            System.out.println("connection builded successfully");
            Statement smt=conn.createStatement();
            ResultSet rs=smt.executeQuery("select * from student");
            {
                while(rs.next())
                {
                    System.out.println("id "+rs.getInt("id")+" name "+rs.getString("name"));
                }
            }
}
    }
}

import java.sql.*;
public class conn{
    public static void main(String[] args) throws SQLException {
        String url="jdbc:mysql://localhost:3306/mits";
        String user="root";
        String pass="Pavan@03";
        try(Connection conn =DriverManager.getConnection(url, user, pass))
        {
            System.out.println("connection builded successfully");
            Statement smt=conn.createStatement(
            ResultSet.TYPE_SCROLL_INSENSITIVE,
            ResultSet.CONCUR_READ_ONLY);
            ResultSet rs=smt.executeQuery("select * from student");
            // System.out.println("ID\tName");
            {
                while(rs.next())
                {
                    System.out.println("id "+rs.getInt(1)+" name "+rs.getString(2));
                }
                System.out.println("");
;                 while(rs.previous())
                {
                    System.out.println("id "+rs.getInt(1)+" name "+rs.getString(2));
                }
            }
           // int s=smt.executeUpdate("create table student(id int primary key,name varchar(12))");
            //int s=smt.executeUpdate("insert into student values(65,'Dharani')");
            // int s=smt.executeUpdate("update student set name='bhavya'where id=65");
            // smt.executeUpdate("insert into student values(17,'gowthami')");
            // smt.executeUpdate("insert into student values(5,'Dharani')");
            // smt.executeUpdate("insert into student values(48,'swapna')");
           // System.out.println("row updated successfully"+s); 
        }
        catch(SQLException e)
        {
            e.printStackTrace();

        }
    }
}

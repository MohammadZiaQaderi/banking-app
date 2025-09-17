import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
public class CreateAccount {
    private Connection conn;
    CreateAccount(Connection conn)
    {
        this.conn=conn;
    }
   public void createAccount(Scanner sc) throws SQLException
   {
     System.out.print("Enter username:");
     String username=sc.nextLine().trim();
     System.out.print("Enter password:");
     String password=sc.nextLine().trim();

     String checkQuery="SELECT username FROM accounts WHERE username=?";
     try(PreparedStatement pstmt=conn.prepareStatement(checkQuery)) 
     {
       pstmt.setString(1, username);
       try(ResultSet result=pstmt.executeQuery()) 
       {
        if(result.next())
        {
             System.out.println("username already exists .");
             return;
        }

       } 
     } 
     
     String insertQuery="INSERT INTO accounts(username,password,balance) VALUES(?,?,?)";

     try(PreparedStatement pstmt=conn.prepareStatement(insertQuery)) 
     {
       pstmt.setString(1, username);
       pstmt.setString(2, password);
       pstmt.setDouble(3, 0.0);
       int rows=pstmt.executeUpdate();
       if(rows>0)
       {
         System.out.println("New Account was created successfully.");
       }
       else
       return;
     } 
   }
}

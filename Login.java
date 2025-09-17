import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
public class Login {
    private Connection conn;
    public Login(Connection conn)
    {
        this.conn=conn;
    }
   public void login(Scanner sc) throws SQLException
   {
     System.out.print("Enter username:");
     String username=sc.nextLine().trim();
     System.out.print("Enter password:");
     String password=sc.nextLine().trim();

     String checkQuery="SELECT username,password,account_id,balance FROM accounts WHERE username=? AND password=?";
     try(PreparedStatement pstmt=conn.prepareStatement(checkQuery)) 
     {
       pstmt.setString(1, username);
       pstmt.setString(2, password);
       try(ResultSet result=pstmt.executeQuery()) 
       {
        if(result.next())
        {
            boolean condition=true;
             System.out.println("login was successfull.");
             while (condition) {
                System.out.println("\nWelcome "+username);
                System.out.println("1. View balance");
                System.out.println("2. Transfer money");
                System.out.println("3. Exit");
                System.out.print("Select option: ");
                int opt=sc.nextInt();
                    switch (opt) {
                    case 1:
                        String balanceQuery="SELECT balance FROM accounts WHERE username=?";
                        try(PreparedStatement stmt=conn.prepareStatement(balanceQuery))
                        {
                          stmt.setString(1, username);
                          ResultSet rs=stmt.executeQuery();
                          if(rs.next())
                          System.out.println("Your balance is."+rs.getString("balance"));
                          else
                          {
                          System.out.println("Failed to fetch data.");
                          return;
                          }
                          rs.close();
                          stmt.close();
                        }
                        break;
                    case 2:
                           
                           Transactions transaction=new Transactions(conn);
                           System.out.print("Enter reciver account number");
                           int reciever=sc.nextInt();
                           System.out.print("Enter amount to transfer: ");
                           int amount = sc.nextInt();
                           int sender=result.getInt("account_id");
                           int balance=result.getInt("balance");
                           transaction.transferMoney(sender, reciever,balance,amount);
                        break;
                    case 3:
                    condition=false;
                    break ;
                    default:
                        System.out.println("Invalid option");
                }
             }
        }
        System.out.println("Wrong credentials .");
        return;
       } 
     } 
     
   }
}

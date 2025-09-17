import java.sql.*;
import java.util.Scanner;

public class App {
    private static Connection conn;
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        boolean condition=true;
        conn=DBConnection.getConn();
        while (condition) {
                System.out.println("\n=== Mini Bank Application ===");
                System.out.println("1. Create Account");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Select option: ");
                int opt=Integer.parseInt(sc.nextLine());
                switch (opt) {
                    case 1:
                        CreateAccount create=new CreateAccount(conn);
                        try {
                             create.createAccount(sc);
                        } catch (SQLException e) {
                            System.out.println("Failed to create new account.");
                        }
                        break;
                    case 2:
                        Login login=new Login(conn);
                          try 
                          {
                             login.login(sc);
                          } 
                        catch (SQLException e) 
                          {
                            System.out.println("Failed to login.");
                          }
                        break;
                    case 3:
                    condition=false;
                    break ;
                    default:
                        System.out.println("Invalid option");
                }
            }
    }            
}

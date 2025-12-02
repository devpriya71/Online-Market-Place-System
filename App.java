package IP;

import java.util.*;
import java.sql.*;

public class App {
    public static Connection con;
    public static Scanner sc;
    static{
        try{
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/OnlineMarketPlace", "root", "");
            System.out.println((con != null) ? "S" : "F");
            sc = new Scanner(System.in);
        } catch(Exception e){
            e.printStackTrace();
        }
    }
    public static void main(String[] args) throws Exception {
        
    }
}

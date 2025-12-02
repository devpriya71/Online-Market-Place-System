package IP;

import java.util.*;
import java.sql.*;
import java.io.*;

public class Seller {
    static Connection con = App.con;
    static Scanner sc;
    static PreparedStatement pst;
    static Hashtable<String, String> sellerList = new Hashtable<>();
    static int sid = 0;
    static void insertSeller(String un ,String pw,String add) throws Exception{
        String s = "{call insertSeller(?,?,?)}";
        pst.setString(1, un);
        pst.setString(2, pw);
        pst.setString(3, add);
        pst.executeUpdate();
        String s2 = "select seller_id from sellers where s_username = ?";
        pst.setString(1, un);
        ResultSet rs = pst.executeQuery();
        rs.next();
        sid = rs.getInt(1);
    }
    static void profile(int s_id)throws Exception{
        String s ="{call profile(?,?,?,?)}";
        pst.setInt(4, s_id);
        ResultSet rs = pst.executeQuery(s);
        rs.next();
        System.out.println("User Name:- "+rs.getString(1));
        int pslength = rs.getString(2).length();
        String pw = "";
        for (int i = 0; i < pslength - 2; i++) {
            pw += "*";
        }
        System.out.println(
                "Password:- " + pw + rs.getString(3).charAt(pslength - 2) + rs.getString(3).charAt(pslength - 1));
        System.out.println("Address:- "+rs.getString(3));
    }
    static void updateProfile(int s_id) throws Exception{
        String s = "{call updateProfile(?,?,?)}";
        System.out.print("Enter New Password:- ");
        pst.setString(1, sc.next());
        System.out.print("Enter New Address:- ");
        pst.setString(2, sc.next());
        pst.setInt(3, s_id);
        int r = pst.executeUpdate();
        System.out.println((r>0)?"Updation Successful":"Updation Unsuccessful");
    }
    static void deleteAccount(int s_id) throws Exception{
        String s = "{call deleteAccount(?)}";
        pst.setInt(1,s_id);
        int r = pst.executeUpdate();
        System.out.println((r>0)?"Deletion Successful":"Deletion Unsuccessful");
    }
}
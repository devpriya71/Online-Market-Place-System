package IP;

import java.io.*;
import java.sql.*;
import java.sql.Date;
import java.util.*;

public class Cart {
    static Scanner sc = App.sc;
    static Connection con = App.con;
    static int productId;
    static int quantity;
    static double price;
    static Statement st;
    static int uid= User.uid;
    static LinkedList<Cart> cartList = new LinkedList<>();

    Cart(int productId, int quantity, double price) {
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }

    static void addToCart() throws Exception {
        int c = 1;
        while (c == 1) {
            System.out.println("1.Add Item\n2.Exit");
            try {
                c = sc.nextInt();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if(c!=1){
                return;
            }
            System.out.print("Enter Product Id that You Want to Add to Cart:- ");
            int p_id = sc.nextInt();
            System.out.print("Enter Quantity:- ");
            int qua = sc.nextInt();
            double total_amt = p_id * qua;
            String GetCartItems = "select product_name,price from products where product_id = " + p_id+";";
            PreparedStatement pst2 = con.prepareStatement(GetCartItems);
            ResultSet rs = pst2.executeQuery();
            String pname = "";
            double pprice = 0;
            while(rs.next()){
                pname = rs.getString(1);
                pprice = rs.getDouble(2);
            }

            String insertCart = "insert into orderitems(product_name,price,quantity,user_id) values(?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(insertCart);
            pst.setString(1, pname);
            pst.setDouble(2, pprice);
            pst.setInt(3, qua);
            pst.setInt(4, uid);
            pst.executeUpdate();
        }
    }

    static void insertOrder(Date today_date, double total_amt, Date delivery_date, int uid) throws Exception {
        String insert = "insert into Orders(order_date,total_amount,delivery_date,user_id) values(?,?,?,?)";
        PreparedStatement pst = con.prepareStatement(insert);
        pst.setDate(1, today_date);
        pst.setDouble(2, total_amt);
        pst.setDate(3, delivery_date);
        pst.setInt(4, uid);
        pst.executeUpdate();
    }

    static double viewCart() throws Exception {
        String s = "{call viewCart(?)}";
        CallableStatement cst = con.prepareCall(s);
        cst.setInt(1, uid);
        ResultSet rs = cst.executeQuery();
        double total_amount = 0;
        while (rs.next()) {
            System.out.print("Product_name:- " + rs.getString(1));
            System.out.print(" Product Price- " + rs.getDouble(2));
            System.out.print(" Quantity:- " + rs.getInt(3) + "\n");
            
            total_amount += rs.getDouble(2) * rs.getInt(3);
        }
        System.out.println("Total Amount:- " + total_amount);
        return total_amount;
    }
}

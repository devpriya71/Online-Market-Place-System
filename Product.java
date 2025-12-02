package IP;

import java.sql.*;
import java.util.*;
import java.io.*;

public class Product {
    static Scanner sc = App.sc;
    static Connection con = App.con;
    static ArrayList<Product> productList = new ArrayList<>();
    public static String product_name;
    public static double price;
    public static String description;
    public static int available_stock;
    public static int seller_id;
    public static String section;
    public static HashMap<Integer,String> product_id_name = new HashMap<>();

    public Product(String product_name, double price, String description, int available_stock, int seller_id,
            String section) throws Exception {
        this.product_name = product_name;
        this.price = price;
        this.description = description;
        this.available_stock = available_stock;
        this.seller_id = seller_id;
        this.section = section;
        insertProduct();
    }

    public static String getProduct_name() {
        return product_name;
    }

    public static void setProduct_name(String product_name) {
        Product.product_name = product_name;
    }

    public static void setPrice(double price) {
        Product.price = price;
    }

    public static void setAvailable_stock(int available_stock) {
        Product.available_stock = available_stock;
    }

    public static void setSection(String section) {
        Product.section = section;
    }

    public static void viewHomePage() throws Exception {
        int choice = 0;
        String s = "";
        do {
            System.out.println("1.Fashion\n2.Grocery\n3.Electronics\n4.Beauty Products\n5.Footwear\n6.Exit");
            System.out.print("Enter Your Choice:- ");
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println(e);
            }
            switch (choice) {
                case 1:
                    s = "Fashion";
                    break;
                case 2:
                    s = "Grocery";
                    break;
                case 3:
                    s = "Electronics";
                    break;
                case 4:
                    s = "Beauty";
                    break;
                case 5:
                    s = "Footwear";
                    break;
                case 6:
                    return;
            }
            String sql = "Select * from Products where section=?";
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, s);
            ResultSet rs = st.executeQuery();
            String filename = "D://" + s + ".txt";
            FileWriter f = new FileWriter(new File(filename));
            while (rs.next()) {
                f.write("Product Id:- " + rs.getInt(1) + "\n");
                f.write("Product Name:- " + rs.getString(2) + "\n");
                f.write("Price:- " + (int) rs.getDouble(4) + "\n");
                f.write("About:- " + rs.getString(5) + "\n");
                String sql1 = "select available_stock from products where product_id=" + rs.getInt(1);
                PreparedStatement pst = con.prepareStatement(sql1);
                ResultSet rs1 = pst.executeQuery();
                rs1.next();
                int stock = rs1.getInt(1);
                if (stock < 10) {
                    f.write("-----Limited Stock Left! Order Fast-----" + "\n");
                }
            }
            f.flush();
            f.close();
            if (choice <= 5 && choice >= 1) {
                System.out.print("Enter Id of the Product Whose Picture You Would Like to See:- ");
                int pid = sc.nextInt();
                String sql2 = "select Photo from products where product_id = ?";
                PreparedStatement pst2 = con.prepareStatement(sql2);
                pst2.setInt(1, pid);
                ResultSet rs2 = pst2.executeQuery();
                while (rs2.next()) {
                    Blob b = rs2.getBlob("photo");
                    byte[] arr = b.getBytes(1, (int) b.length());
                    FileOutputStream fos = new FileOutputStream("D://ProductPhoto.jpg");
                    fos.write(arr);
                    fos.close();
                }
            }
        } while (choice <= 5);
    }

    public static void updateProduct() throws Exception {
        int choice = 0;
        String s1 = "update set product_name=?,price=?,available_stock=?,section=? from products where product_id=?";
        PreparedStatement pst1 = con.prepareStatement(s1);
        System.out.print("Enter Product Name:- ");
        String productname = sc.next();sc.next();
        pst1.setString(1, productname);
        System.out.print("Enter Product Price:- ");
        double p_price = sc.nextDouble();
        pst1.setDouble(2, p_price);
        System.out.print("Enter Product Stock:- ");
        int p_stock = sc.nextInt();
        pst1.setInt(3, p_stock);
        System.out.println("Product Section:- ");
        String p_section = sc.next();
        pst1.setString(4, p_section);
        System.out.print("Enter Product Id:-");
        pst1.setInt(5, sc.nextInt());
        int r = pst1.executeUpdate();
        if (r > 0) {
            for (Product product : productList) {
                if (product.product_name.equals(productname)) {
                    product.setProduct_name(productname);
                    product.setPrice(p_price);
                    product.setAvailable_stock(p_stock);
                    product.setSection(p_section);
                }
            }
        }
        System.out.println((r > 0) ? "Updated Successfully" : "Updation Failure");
    }

    public static void insertProduct() throws Exception {
        String s = "insert into Products(product_name,photo,price,description,available_stock,seller_id,section) values(?,?,?,?,?,?,?)";
        PreparedStatement pst = con.prepareStatement(s);
        pst.setString(1, product_name);
        pst.setDouble(3, price);
        pst.setString(4, description);
        pst.setInt(5, available_stock);
        pst.setInt(6, seller_id);
        pst.setString(7, section);
        System.out.print("Enter Product Photo's file name");
        String filename = "D://" + sc.next();
        FileInputStream fis = new FileInputStream(new File(filename));
        pst.setBinaryStream(2, fis);
        int r = pst.executeUpdate();
        System.out.println((r > 0) ? "Insertion Done" : "Insertion Failed");
    }

    public static void deleteProduct() throws Exception {
        String s = "Delete from products where product_id=?";
        PreparedStatement pst = con.prepareStatement(s);
        System.out.print("Enter Id:- ");
        pst.setInt(1, sc.nextInt());
        System.out.print("Enter Product Name:- ");
        String p_name = sc.next();
        System.out.println("Are You Sure You Would Like to Delete Your Account?\n1.Sure\n2.Cancel");
        int desc = sc.nextInt();
        pst.executeUpdate();
        con.setAutoCommit(false);
        switch (desc) {
            case 1:
                for (Product product : productList) {
                    if (product.getProduct_name().equals(p_name)) {
                        productList.remove(product);
                    }
                }
                con.commit();
                System.out.println("Deletion Done");
                break;
            case 2:
                con.rollback();
                System.out.println("Deletion Failed");
                break;
            default:
                System.out.println("Invalid choice");
                break;
        }

    }
}

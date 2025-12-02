package IP;

import java.sql.*;
import java.util.*;
import java.io.*;

public class User {
    static boolean userLoginStatus;
    static Scanner sc = new Scanner(System.in);
    static HashMap<String, String> un_pw = new HashMap<>();
    static String user_name;
    static Connection con = App.con;
    static HashMap<Integer, String> user_id_name = new HashMap<>();
    static LinkedList<User> userList = new LinkedList<>();
    static String username;
    static String password;
    static String address;
    static String dob;
    static HashMap<String, String> sellerList = new HashMap<>();
    static Hashtable<Integer, String> seller_id_un = new Hashtable<>();
    static boolean sellerLoginStatus;
    static String seller_usename;
    static int uid = 0;

    User(String username, String password, String address, String dob) {
        this.username = username;
        this.password = password;
        this.address = address;
        this.dob = dob;
    }

    public static void setPassword(String password) {
        User.password = password;
    }

    public static void setAddress(String address) {
        User.address = address;
    }

    public static String getUsername() {
        return username;
    }

    public static String getPassword() {
        return password;
    }

    public static String getAddress() {
        return address;
    }

    public static String getDob() {
        return dob;
    }

    public static void login() throws Exception {
        int maxChances = 3;
        System.out.print("Enter Username:- ");
        String username = sc.next();
        boolean c = un_pw.containsKey(username);
        boolean d = sellerList.containsKey(username);
        do {
            if (c) {
                System.out.println("Enter Password:- ");
                String password = sc.next();
                boolean b = true;
                if (maxChances == 0) {
                    System.out.println("No Chances Left!");
                }
                if (password.equals(un_pw.get(username))) {
                    // do {
                    // String captcha = (int) Math.floor(Math.random() * 10) + "pQ"
                    // + (int) Math.floor(Math.random() * 10) + "G"
                    // + (int) Math.floor(Math.random() * 10) + "a";
                    // System.out.println("[" + captcha + "]");
                    // System.out.print("Enter Above Captcha:- ");
                    // String user_captcha = sc.next();
                    // if (user_captcha.equals(captcha)) {
                    System.out.println("-----Login As a User Successful-----");
                    user_name = username;
                    userLoginStatus = true;
                    b = false;
                    // }
                    // } while (b);
                    return;
                } else {
                    maxChances--;
                }
            } else if (d) {
                System.out.println("Enter Password:- ");
                String password = sc.next();
                if (password.equals(sellerList.get(username))) {
                    sellerLoginStatus = true;
                    System.out.println("-----Login As a Seller Successful-----");
                    seller_usename = username;
                    d = false;
                } else {
                    maxChances--;
                }
            } else if (c != true && d != true) {
                System.out.println("Username Not Found!");
                return;
            }
        } while (maxChances > 0);
    }

    public static void insertUser() throws Exception {
        String sql = "insert into users(user_name,user_pw,user_add,dob) values (?,?,?,?)";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, User.getUsername());
        pst.setString(2, User.getPassword());
        pst.setString(3, User.getAddress());
        pst.setString(4, User.getDob());
        pst.executeUpdate();
    }

    public static void updateUser() throws Exception {
        System.out.println("1.Password Change\n2.Address Change\n3.Exit");
        System.out.print("Enter Your Choice:- ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.print("Enter Password:- ");
                String pw = sc.next();
                for (User u : userList) {
                    if (u.getUsername().equals(user_name)) {
                        u.setPassword(pw);
                    }
                }
                break;
            case 2:
                System.out.print("Enter Address:- ");
                String Address = sc.nextLine();
                sc.nextLine();
                for (User u : userList) {
                    if (u.getUsername().equals(user_name)) {
                        u.setAddress(address);
                    }
                }
                break;
            case 3:
                return;
        }
        String sql = "update users set user_pw=?,user_add=? where user_name=?";
        PreparedStatement pst = con.prepareStatement(sql);
        for (User u : userList) {
            if (u.getUsername().equals(user_name)) {
                pst.setString(1, User.getPassword());
                pst.setString(2, User.getAddress());
                pst.setString(3, user_name);
            }
        }
        int r = pst.executeUpdate();
        System.out.println((r > 0) ? "-----Value Changed Successfully-----"
                : "Value Can't be Changed due to some reason");
        return;
    }

    public static void deleteUser() throws Exception {
        System.out.println("Are You Sure You Would Like to Delete Your Account?\n1.Sure\n2.Cancel");
        int desc = sc.nextInt();
        con.setAutoCommit(false);
        String sql = "delete from users where user_name=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, user_name);
        pst.executeUpdate();
        switch (desc) {
            case 1:
                for (User u : userList) {
                    if (u.getUsername().equals(user_name)) {
                        userList.remove(u);
                    }
                }
                con.commit();
                System.out.println("Deletion Done");
                break;
            case 2:
                con.rollback();
                break;
            default:
                System.out.println("Invalid choice");
                break;
        }
    }

    public static void registration() throws Exception {
        System.out.println("Enter Username:- ");
        String username = sc.next();
        boolean b = true;
        String password = null;
        while (b) {
            System.out.print(
                    "Enter Password(length should be 8 and must contain a digit,a Capital letter,a Small letter and a special letter):- ");
            password = sc.next();
            if (password_verification(password) && password.length() >= 8) {
                System.out.println("-----Password is set Successfully-----");
                b = false;
            } else {
                System.out.println("Weak Password,Try Again!");
            }
        }
        int b3 = 3;
        do {
            String captcha = (int) Math.floor(Math.random() * 10) + "pQ" + (int) Math.floor(Math.random() * 10) + "G"
                    + (int) Math.floor(Math.random() * 10) + "a";
            System.out.println("[" + captcha + "]");
            System.out.print("Enter Above Captcha:- ");
            String user_captcha = sc.next();
            if (user_captcha.equals(captcha)) {
                break;
            } else {
                b3--;
            }
        } while (b3 > 0);
        System.out.print("Enter Address:- ");
        String address = sc.nextLine();
        sc.nextLine();
        System.out.println("User or Seller? ");
        String op = sc.next();
        if (op.equalsIgnoreCase("user")) {
            do {
                try {
                    System.out.print("Enter Date Of Birth(YYYY-MM-DD):- ");
                    String dob = sc.next();
                    User u = new User(username, password, address, dob);
                    userList.add(u);
                    insertUser();
                } catch (SQLException e) {
                    
                }
            } while (dob == null);
        } else {
            Seller.insertSeller(username, password, address);
        }
    }

    public static void ViewProfile() throws Exception {
        if (userLoginStatus == true) {
            String sql = "select * from users where user_name = ?";
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, user_name);
            ResultSet rs = st.executeQuery();
            rs.next();
            System.out.println("UserName:- " + rs.getString(2));
            int pslength = rs.getString(3).length();
            String pw = "";
            for (int i = 0; i < pslength - 2; i++) {
                pw += "*";
            }
            System.out.println(
                    "Password:- " + pw + rs.getString(3).charAt(pslength - 2) + rs.getString(3).charAt(pslength - 1));
            System.out.println("Address:- " + rs.getString(4));
            System.out.println("Date Of Birth:- " + rs.getDate(5) + "\n");
        } else {
            System.out.println("You Have not logged in yet!");
        }
    }

    public static boolean isSpecialCharacter(char ch) {
        String specialChars = "!@#$%^&*()-_=+[]{}|;':\",.<>/?";
        return specialChars.indexOf(ch) != -1;
    }

    public static boolean password_verification(String pw) {
        int digitCount = 1;
        int lowerCaseCount = 1;
        int upperrCaseCount = 1;
        int specialCharCount = 1;

        for (int i = 0; i < pw.length(); i++) {
            char c = pw.charAt(i);
            if (Character.isDigit(c)) {
                if (digitCount == 0) {
                    continue;
                } else {
                    digitCount--;
                }
            } else if (Character.isUpperCase(c)) {
                if (upperrCaseCount == 0) {
                    continue;
                } else {
                    upperrCaseCount--;
                }
            } else if (Character.isLowerCase(c)) {
                if (lowerCaseCount == 0) {
                    continue;
                } else {
                    lowerCaseCount--;
                }
            } else if (isSpecialCharacter(c)) {
                if (specialCharCount == 0) {
                    continue;
                } else {
                    specialCharCount--;
                }
            }
        }
        int count = digitCount + upperrCaseCount + lowerCaseCount + specialCharCount;
        if (count == 0) {
            return true;
        } else {
            return false;
        }
    }

    static void addToArrayList() throws Exception {
        String s = "select user_name,user_pw,user_add,dob,user_id from Users";
        PreparedStatement pst = con.prepareStatement(s);
        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            int userid = rs.getInt(5);
            String username = rs.getString(1);
            String pw = rs.getString(2);
            String add = rs.getString(3);
            String dob = rs.getString(4);
            User u = new User(username, pw, add, dob);
            userList.add(u);
            un_pw.put(username, pw);
            user_id_name.put(userid, username);
        }
    }

    static void addToSeller() throws Exception {
        String s = "select seller_id,s_username,s_password from Sellers";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(s);
        while (rs.next()) {
            int sid = rs.getInt(1);
            String un = rs.getString(2);
            String pw = rs.getString(3);
            sellerList.put(un, pw);
            seller_id_un.put(sid, un);
        }
    }

    static {
        try {
            addToArrayList();
            addToSeller();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    

    public static void main(String[] args) throws Exception {
        System.out.println("----------Welcome to Online Market Place System----------");
        int choice = 0;
        Connection con = App.con;
        System.out.println((con != null) ? "S" : "F");

        do {
            System.out.println("1.Login\n2.Register\n3.Continue As Guest(Limited Options)");
            System.out.print("Enter Your Choice:- ");
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println(e);
                return;
            }
            switch (choice) {
                case 1:
                    login();
                    int ch = 0;
                    if (userLoginStatus == true) {
                        do {
                            System.out
                                    .println("1.Homepage\n2.Your Profile\n3.Order History\n4.Add To Cart\n5.View Cart");
                            System.out.println(
                                    "6.Make Order\n7.Get Payment Details\n8.Update Details\n9.Delete Account\n10.Exit");
                            System.out.print("Enter Your choice:- ");
                            
                            for (Map.Entry<Integer, String> entry : user_id_name.entrySet()) {
                                if (entry.getValue().equals(user_name)) {
                                    uid = entry.getKey();
                                    break;
                                }
                            }
                            try {
                                ch = sc.nextInt();
                            } catch (Exception e) {
                                System.out.println(e);
                                return;
                            }
                            switch (ch) {
                                case 1:
                                    Product.viewHomePage();
                                    break;
                                case 2:
                                    ViewProfile();
                                    break;
                                case 3:
                                    Order.orderHistory(uid);
                                    break;
                                case 4:
                                    Cart.addToCart();
                                    break;
                                case 5:
                                    double k = Cart.viewCart();
                                    break;
                                case 6:
                                    Order.makeOrder();
                                    break;
                                case 7:
                                    Payment.paymentHistory();
                                    break;
                                case 8:
                                    updateUser();
                                    break;
                                case 9:
                                    deleteUser();
                                    break;
                                case 10:ch=10;
                                    return;
                                default:
                                    System.out.println("Please Enter Valid Input");
                                    break;
                            }
                        } while (ch <= 4);
                    } else if (sellerLoginStatus == true) {
                        int ch2 = 0;
                        do {
                            System.out.println(
                                    "1.Your Profile\n2.Update Product Details\n3.Add Product\n4.Delete Product\n5.Exit");
                            System.out.println("Enter Your Choice:- ");
                            try {
                                ch2 = sc.nextInt();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            int sid = 0;
                            for (Map.Entry<Integer, String> entry : seller_id_un.entrySet()) {
                                if (entry.getValue().equals(user_name)) {
                                    sid = entry.getKey();
                                }
                            }

                            switch (ch2) {
                                case 1:
                                    Seller.profile(sid);
                                    break;
                                case 2:
                                    Product.updateProduct();
                                    break;
                                case 3:
                                    Product.insertProduct();
                                    break;
                                case 4:
                                    Product.deleteProduct();
                                    break;
                                case 5:
                                    Seller.updateProfile(sid);
                                    break;
                                case 6:
                                    Seller.deleteAccount(sid);
                                    break;
                                case 7:
                                    return;
                                default:
                                    System.out.println("Enter Valid Choice");
                            }

                        } while (ch <= 5 && ch >= 1);
                    }
                    break;
                case 2:
                    registration();
                    int ch1 = 0;
                    if (userLoginStatus == true) {
                        do {
                            System.out.println("1.Homepage\n2.Your Profile\n3.Exit");
                            System.out.print("Enter Your choice:- ");

                            try {
                                ch1 = sc.nextInt();
                            } catch (Exception e) {
                                System.out.println(e);
                                return;
                            }
                            switch (ch1) {
                                case 1:
                                    Product.viewHomePage();
                                    break;
                                case 2:
                                    ViewProfile();
                                    break;
                                case 3:
                                    return;
                                default:
                                    System.out.println("Please Enter Valid Input");
                                    break;
                            }
                        } while (ch1 <= 3);
                    } else {
                        System.out.println("Can't Login!Try Again");
                    }
                    break;
                case 3:
                    Product.viewHomePage();
                    break;
                default:
                    System.out.println("Invalid Input");
                    return;
            }
        } while (choice <= 5);
    }
}

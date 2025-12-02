package IP;

import java.io.*;
import java.sql.*;
import java.sql.Date;
import java.util.*;


class Node {
    String data;
    Node next;
    Node prev;

    // Constructor
    public Node(String data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
} 
class DoublyLinkedList {
    Node head; // Head of the list

    // Constructor
    public DoublyLinkedList() {
        this.head = null;
    }

    // Method to insert a new node at the front of the list
    public void insertFront(String data) {
        Node n = new Node(data);
        n.next = head;
        if (head != null) {
            head.prev = n;
        }
        head = n;
    }

    // Method to insert a new node at the end of the list
    public void insertEnd(String data) {
        Node n = new Node(data);
        if (head == null) {
            head = n;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = n;
        n.prev = temp;
    }

    // Method to print the list from front to end
    public void displayForward() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Method to print the list from end to front
    public void displayBackward() {
        Node temp = head;
        if (temp == null) return;

        // Traverse to the last node
        while (temp.next != null) {
            temp = temp.next;
        }

        // Traverse backward
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    //Method to empty the list(For History Clear Option)
    public void clearList(){
        head = null;
    }
}

public class Order {
    static Scanner sc = App.sc;
    static Connection con = App.con;
    static int uid = User.uid;
    static Statement st;
    static DoublyLinkedList dll;

    public static void orderHistory(int uid) throws Exception {
        String s = "Select order_date,total_amount,delivery_date from Orders where user_id =?";
        PreparedStatement st = con.prepareStatement(s);
        st.setInt(1, uid);
        ResultSet rs = st.executeQuery();
        while (rs.next()) {
            System.out.println("Order Date:- " + rs.getString(1));
            System.out.print(" Total Amount:- " + rs.getDouble(2));
            System.out.print(" Delivery Date:- " + rs.getString(3) + "\n");
        }
    }

    public static void makeOrder() throws Exception {
        System.out.println("These are the final items on your cart...");
        double total_amt = Cart.viewCart();
        System.out.print("Would You Like to Place Order for these items:= ");
        String ans = sc.next();
        if (ans.equalsIgnoreCase("yes")) {
            boolean payment_status = Payment.makePayment(total_amt);

            //insert into orders only if payment is successful
            if (payment_status == true) {
                System.out.println("Your Order is Placed");
                // get today's date
                String getTodaysDate = "select current_date";
                ResultSet rs2 = st.executeQuery(getTodaysDate);
                rs2.next();
                Date today_date = rs2.getDate(1);

                // set delivery date after 5 days of current date
                String getDeliveryDate = "select current_date+interval 5 day";
                ResultSet rs3 = st.executeQuery(getDeliveryDate);
                rs3.next();
                Date delivery_date = rs3.getDate(1);
                insertOrder(today_date, total_amt, delivery_date);
            } else {
                System.out.println("Your Order is not Placed!");
                System.exit(0);
            }
        } else {
            System.out.println("Your Order is not Placed!");
        }
        System.out.println("Enter 0 to Close App");
        int c = sc.nextInt();
        if (c == 0) {
            System.exit(0);
        }
    }

    public static void insertOrder(Date tdate, double price, Date ddate) throws Exception {
        
        //call procedure to insert into Orders Table
        String s = "{call insertOrders(?,?,?)}";
        CallableStatement cst = con.prepareCall(s);
        cst.setDouble(1, price);
        cst.setDate(2, tdate);
        cst.setDate(3, ddate);
        cst.setInt(4, uid);
    }
}

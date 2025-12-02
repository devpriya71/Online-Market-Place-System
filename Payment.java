package IP;

import java.sql.*;
import java.util.*;
import java.io.*;

public class Payment {
    static Scanner sc = App.sc;
    static Connection con = App.con;
    static int uid = User.uid;
    Hashtable<String, Integer> hs = new Hashtable<>();

    public static boolean makePayment(double amt) throws Exception {
        // Collect and validate card details
        System.out.print("Enter Card Number: ");
        String cardNumber = sc.next().trim();
        if (!validateCardNumber(cardNumber)) {
            System.out.println("Invalid card number. Payment failed.");
            return false;
        } 

        System.out.print("Enter Expiration Date (MM/YY): ");
        String expirationDate = sc.next().trim();
        if (!validateExpirationDate(expirationDate)) {
            System.out.println("Invalid expiration date. Payment failed.");
            return false;
        }

        System.out.print("Enter CVV: ");
        String cvv = sc.next().trim();
        if (!validateCVV(cvv)) {
            System.out.println("Invalid CVV. Payment failed.");
            return false;
        }

        System.out.print("Enter Cardholder Name: ");
        String cardholderName = sc.next().trim();
        sc.nextLine();
        // Assuming the payment processing is successful
        System.out.println("Processing payment...");
        // Simulating payment processing delay
        Thread.sleep(2000);
        System.out.println("Payment successful! Amount: " + amt);
        String type = "Card";
        insertIntoPayment(amt,type);
        return true;
    }

    // Validate card number (simple length check)
    private static boolean validateCardNumber(String cardNumber) {
         // Check if card number has 16 digits
         return (cardNumber.length()==16);
    }

    // Validate expiration date (simple MM/YY format check)
    private static boolean validateExpirationDate(String expirationDate) {
        return expirationDate.matches("(0[1-9]|1[0-2])/\\d{2}"); // Check if expiration date is in MM/YY format
    }

    // Validate CVV (simple length check for 3 or 4 digits)
    private static boolean validateCVV(String cvv) {
        // Check if CVV is 3 or 4 digits
        return (cvv.length()==3||cvv.length()==4);
    }

    static void insertIntoPayment(double amount,String type) throws Exception{
        String s = "insert into Payment(amount,type,user_id) values(?,?,?)";
        PreparedStatement pst = con.prepareStatement(s);
        pst.setDouble(1, amount);
        pst.setString(2, type);
        pst.setInt(3, uid);
        int r = pst.executeUpdate();
        System.out.println((r>0)?"Insertion Successful": "Insertion Unsuccessful");
    }
    /* static void generateBill(){
        String s = "";
    } */

    static void paymentHistory() throws Exception{
        String s = "select payment_date,amount,type from payment where payment_id=?";
        PreparedStatement pst = con.prepareStatement(s);
        pst.setInt(1, uid);
        ResultSet rs = pst.executeQuery();
        while(rs.next()){
            System.out.print("Payment Date:- "+rs.getDate(1));
            System.out.print(" Amount:- "+rs.getDouble(2));
            System.out.print(" Type:- "+rs.getString(3)+"\n");
        }
    }
}

package com.methods;
import java.util.Scanner;

public class Constructor04 {

    String model;
    int quantity;
    double price;
    double deliveryCharge;
    double mobileCost;
    double finalBill;

    // Constructor 1
    Constructor04(String model) {
        this(model, 0, 0.0, 0.0);
    }

    // Constructor 2
    Constructor04(String model, int quantity) {
        this(model, quantity, 0.0, 0.0);
    }

    // Constructor 3
    Constructor04(String model, int quantity, double price) {
        this(model, quantity, price, 0.0);
    }

    // Constructor 4
    Constructor04(String model, int quantity, double price,
               double deliveryCharge) {

        this.model = model;
        this.quantity = quantity;
        this.price = price;
        this.deliveryCharge = deliveryCharge;

        mobileCost = price * quantity;
        finalBill = mobileCost + deliveryCharge;
    }

    void displayBill() {
        System.out.println("\n----- MOBILE BILL -----");
        System.out.println("Mobile Model     : " + model);
        System.out.println("Price            : " + price);
        System.out.println("Quantity         : " + quantity);
        System.out.println("Mobile Cost      : " + mobileCost);
        System.out.println("Delivery Charge  : " + deliveryCharge);
        System.out.println("Final Bill       : " + finalBill);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Mobile Model: ");
        String model = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter Mobile Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Delivery Charge: ");
        double deliveryCharge = sc.nextDouble();

        Constructor04 bill = new Constructor04(
            model, quantity, price, deliveryCharge
        );

        bill.displayBill();
    }
}

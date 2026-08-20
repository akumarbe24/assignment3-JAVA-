package food.service;

import food.model.Discountable;
import food.model.FoodOrder;

public class OrderService {

    public static void displayBill(FoodOrder order) {

        double bill = order.getAmount();
        double discount = ((Discountable) order).applyDiscount();
        double delivery = order.calculateDeliveryCharge();
        double finalAmount = bill - discount + delivery;

        System.out.println("----------------------------");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Bill: Rs. " + bill);
        System.out.println("Discount: Rs. " + discount);
        System.out.println("Delivery Charge: Rs. " + delivery);
        System.out.println("Final Payable: Rs. " + finalAmount);
        System.out.println("----------------------------");
    }
}
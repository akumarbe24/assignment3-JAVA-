package food.main;

import food.model.FoodOrder;
import food.model.RegularOrder;
import food.model.PremiumOrder;
import food.service.OrderService;
import food.utility.OrderUtility;

public class Main {

    public static void main(String[] args) {

        FoodOrder[] orders = new FoodOrder[3];

        orders[0] = new RegularOrder(101, "Abhay", 1000);
        orders[1] = new PremiumOrder(102, "Rahul", 2000);
        orders[2] = new RegularOrder(103, "Aman", 1500);

        for (FoodOrder order : orders) {

            if (OrderUtility.validateAmount(order.getAmount())
                    && OrderUtility.validateCustomerName(
                            order.getCustomerName())) {

                System.out.println(
                        OrderUtility.generateSummary(
                                order.getOrderId(),
                                order.getCustomerName(),
                                order.getAmount()
                        )
                );

                OrderService.displayBill(order);
            }
        }

        FoodOrder.displayTotalOrders();
    }
}
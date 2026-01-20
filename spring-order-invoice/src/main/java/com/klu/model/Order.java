package com.klu.model;

import java.util.List;

public class Order {

    private String orderId;
    private String customerName;
    private double discountRate;

    // item details as lists (NO associations)
    private List<String> products;
    private List<Integer> qtys;
    private List<Double> prices;

    // setters for Spring
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setDiscountRate(double discountRate) {
        this.discountRate = discountRate;
    }

    public void setProducts(List<String> products) {
        this.products = products;
    }

    public void setQtys(List<Integer> qtys) {
        this.qtys = qtys;
    }

    public void setPrices(List<Double> prices) {
        this.prices = prices;
    }

    public void printInvoice() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("------------------------");

        double total = 0;

        for (int i = 0; i < products.size(); i++) {
            double lineTotal = qtys.get(i) * prices.get(i);
            total += lineTotal;

            System.out.println(
                products.get(i) + " x" + qtys.get(i) +
                " @" + prices.get(i) + " = " + lineTotal
            );
        }

        double discount = total * (discountRate / 100);

        System.out.println("------------------------");
        System.out.println("Total: " + total);
        System.out.println("Discount (" + discountRate + "%): " + discount);
        System.out.println("Payable: " + (total - discount));
    }
}

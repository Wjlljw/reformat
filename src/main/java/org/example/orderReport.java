package org.example;

public class orderReport {
    private final OrderProcessingSystem orderProcessingSystem;

    public orderReport (OrderProcessingSystem orderProcessingSystem) {
        this.orderProcessingSystem = orderProcessingSystem;
    }

    public String generateReport () {
        String report = getReport();

        for (String item : orderProcessingSystem.getItems()) {
            report = report + "- " + item + "\n";
        }

        report = report + "Total Amount: $" + orderProcessingSystem.getTotalAmount() + "\n";
        report = report + "====================";
        return report;
    }

    String getReport () {
        String report = "=== ORDER REPORT ===\n";
        report = report + "Order ID: " + orderProcessingSystem.getOrderId() + "\n";
        report = report + "Customer: " + orderProcessingSystem.getCustomerName() + "\n";
        report = report + "Email: " + orderProcessingSystem.getCustomerEmail() + "\n";
        report = report + "Status: " + orderProcessingSystem.getStatus() + "\n";
        report = report + "Items:\n";
        return report;
    }
}
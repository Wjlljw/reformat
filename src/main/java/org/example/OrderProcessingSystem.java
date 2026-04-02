package org.example;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrderProcessingSystem {

    // 混杂的数据字段
    private String orderId;
    private String customerName;
    private String customerEmail;
    private double totalAmount;
    private boolean isVip;
    private List<String> items;
    private String status;
    private Date createDate;
    // ... 假设这里还有50个其他字段 ...

    public OrderProcessingSystem(String orderId, String customerName, String customerEmail) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.items = new ArrayList<>();
        this.status = "NEW";
        this.createDate = new Date();
    }

    /**
     * 这是一个巨大的公共方法，做了太多事情：
     * 1. 校验数据
     * 2. 计算价格
     * 3. 更新状态
     * 4. 发送日志（模拟）
     */
    public void processOrder() {
        // 1. 复杂的校验逻辑（应该提取）
        if (orderId == null || orderId.isEmpty()) {
            System.err.println("Order ID is missing");
            return;
        }
        if (customerName == null || customerName.isEmpty()) {
            System.err.println("Customer name is missing");
            return;
        }
        if (items == null || items.isEmpty()) {
            System.err.println("Items are missing");
            return;
        }

        // 2. 复杂的计算逻辑（应该提取）
        double baseTotal = 0;
        for (int i = 0; i < items.size(); i++) {
            // 模拟根据商品名查价格，这里逻辑应该分离
            String item = items.get(i);
            if (item.equals("LAPTOP")) {
                baseTotal += 1000;
            } else if (item.equals("MOUSE")) {
                baseTotal += 20;
            } else {
                baseTotal += 10; // 默认价格
            }
        }

        // 3. 折扣逻辑
        if (isVip) {
            baseTotal = baseTotal * 0.9;
        }
        // 促销逻辑
        if (baseTotal > 500) {
            baseTotal = baseTotal - 50;
        }

        this.totalAmount = baseTotal;
        this.status = "PROCESSED";

        // 4. 混杂的日志记录
        System.out.println("Processing order: " + orderId + " for " + customerName + " Total: " + totalAmount);
    }

    /**
     * 另一个混杂的方法：生成报表字符串
     */
    public String generateReport() {
        String report = "=== ORDER REPORT ===\n";
        report = report + "Order ID: " + orderId + "\n";
        report = report + "Customer: " + customerName + "\n";
        report = report + "Email: " + customerEmail + "\n";
        report = report + "Status: " + status + "\n";
        report = report + "Items:\n";

        // 字符串拼接性能差且难看
        for (String item : items) {
            report = report + "- " + item + "\n";
        }

        report = report + "Total Amount: $" + totalAmount + "\n";
        report = report + "====================";
        return report;
    }

    /**
     * 私有辅助方法：用于计算税费，但逻辑写得很乱
     */
    private double calcTax(double amount, String region) {
        double tax = 0;
        if (region.equals("US")) {
            tax = amount * 0.08;
        } else if (region.equals("CN")) {
            tax = amount * 0.13;
        } else if (region.equals("EU")) {
            tax = amount * 0.20;
        } else {
            tax = 0;
        }
        return tax;
    }


    public void addItem(String item) { this.items.add(item); }
    public void setVip(boolean vip) { isVip = vip; }
    // ...
}
package org.example;

import lombok.Data;
import org.example.dto.TaxCalculationParams;
import org.example.util.TaxUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class OrderProcessingSystem implements Iorder {

    public static final String LAPTOP = "LAPTOP";
    public static final String MOUSE = "MOUSE";
    public static final String STATUS = "NEW";
    private final orderReport orderReport = new orderReport(this);

    // 混杂的数据字段
    private String orderId;
    private String customerName;
    private String customerEmail;
    private double totalAmount;
    private boolean isVip;
    private List<String> items;
    private String status;
    private Date createDate;

    public OrderProcessingSystem(String orderId, String customerName, String customerEmail) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.items = new ArrayList<>();
        this.status = STATUS;
        this.createDate = new Date();
    }


    public void processOrder() {
        // 1. 复杂的校验逻辑（应该提取）
        if (validateOrder()) {
            return;
        }

        // 2. 复杂的计算逻辑（应该提取）
        double baseTotal = getPrice();

        // 3. 折扣逻辑
        baseTotal = getDiscountPrice(baseTotal);

        this.totalAmount = baseTotal;
        this.status = "PROCESSED";

        TaxCalculationParams params = new TaxCalculationParams(this.totalAmount, "CN");

        double tax = TaxUtil.calcTax(params);

        System.out.println("计算出的税费: " + tax);

        // 4. 混杂的日志记录
        printResult();
    }

    private boolean validateOrder() {
        if (orderId == null || orderId.isEmpty()) {
            System.err.println("Order ID is missing");
            return true;
        }
        if (customerName == null || customerName.isEmpty()) {
            System.err.println("Customer name is missing");
            return true;
        }
        if (items == null || items.isEmpty()) {
            System.err.println("Items are missing");
            return true;
        }
        return false;
    }

    private double getPrice() {
        double baseTotal = 0;
        for (int i = 0; i < items.size(); i++) {
            // 模拟根据商品名查价格，这里逻辑应该分离
            String item = items.get(i);
            if (item.equals(LAPTOP)) {
                baseTotal += 1000;
            } else if (item.equals(MOUSE)) {
                baseTotal += 20;
            } else {
                baseTotal += 10; // 默认价格
            }
        }
        return baseTotal;
    }

    private double getDiscountPrice(double baseTotal) {
        if (isVip) {
            baseTotal = baseTotal * 0.9;
        }
        // 促销逻辑
        if (baseTotal > 500) {
            baseTotal = baseTotal - 50;
        }
        return baseTotal;
    }

    private void printResult() {
        System.out.println("Processing order: " + orderId + " for " + customerName + " Total: " + totalAmount);
    }

    /**
     * 另一个混杂的方法：生成报表字符串
     */
    public String generateReport() {
        return orderReport.generateReport();
    }

    private String getReport () {
        return orderReport.getReport();
    }


    public void addItem(String item) { this.items.add(item); }

    public void setVip(boolean vip) { isVip = vip; }

}
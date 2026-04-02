package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println(">>> 开始测试订单处理系统 <<<");

        // 1. 初始化订单系统 (模拟一个订单)
        // 使用构造函数传入基础信息
        OrderProcessingSystem orderSystem = new OrderProcessingSystem("ORD-1001", "张三", "zhangsan@example.com");

        // 2. 添加商品
        // 调用 addItem 方法添加商品，这些常量定义在 OrderProcessingSystem 中
        orderSystem.addItem(OrderProcessingSystem.LAPTOP);
        orderSystem.addItem(OrderProcessingSystem.LAPTOP);
        orderSystem.addItem(OrderProcessingSystem.MOUSE);

        // 3. 设置用户状态
        // 模拟 VIP 用户，这将影响 getDiscountPrice 的计算结果
        orderSystem.setVip(true);

        System.out.println("\n>>> 正在处理订单...");
        // 4. 执行核心业务逻辑
        // 这一步会触发校验、计算总价、打折、更新状态等一系列操作
        orderSystem.processOrder();

        System.out.println("\n>>> 生成订单报表...");
        // 5. 生成并打印报表
        // 调用 generateReport 获取格式化后的字符串
        String report = orderSystem.generateReport();
        System.out.println(report);

        System.out.println("\n>>> 测试结束 <<<");
    }
}
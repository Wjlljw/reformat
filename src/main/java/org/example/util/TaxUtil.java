package org.example.util;

import org.example.dto.TaxCalculationParams;

public class TaxUtil {
    public TaxUtil () {
    }

    /**
     * 私有辅助方法：用于计算税费，但逻辑写得很乱
     */
    public static double calcTax (TaxCalculationParams taxCalculationParams) {
        double tax = 0;
        if (taxCalculationParams.region().equals("US")) {
            tax = taxCalculationParams.amount() * 0.08;
        } else if (taxCalculationParams.region().equals("CN")) {
            tax = taxCalculationParams.amount() * 0.13;
        } else if (taxCalculationParams.region().equals("EU")) {
            tax = taxCalculationParams.amount() * 0.20;
        } else {
            tax = 0;
        }
        return tax;
    }
}
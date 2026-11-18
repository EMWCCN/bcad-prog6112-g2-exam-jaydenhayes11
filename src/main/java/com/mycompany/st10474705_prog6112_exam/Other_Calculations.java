
package com.mycompany.st10474705_prog6112_exam;


public class Other_Calculations
        implements ProductCalculations {

    private final double price;
    public Other_Calculations(double price) {

        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException(
                    "Price must be a valid non-negative number.");
        }

        this.price = price;
    }

    @Override
    public double GetVat() {
        return price * 0.15;
    }

    @Override
    public double GetCommission() {
        return price * 0.05;
    }

    @Override
    public double GetTotal() {
        return price + GetVat() + GetCommission();
    }
}


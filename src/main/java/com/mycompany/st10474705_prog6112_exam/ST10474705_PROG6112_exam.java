
package com.mycompany.st10474705_prog6112_exam;
    
        
public class ST10474705_PROG6112_exam implements Product {

    private final String[] productNames;
    private final int[][] sales;

    public ST10474705_PROG6112_exam(String[] productNames, int[][] sales) {
        if (productNames == null || sales == null ||
                productNames.length == 0 ||
                productNames.length != sales.length) {
            throw new IllegalArgumentException("Invalid sales data");
        }

        for (int i = 0; i < sales.length; i++) {
            if (productNames[i] == null ||
                    sales[i] == null ||
                    sales[i].length == 0) {
                throw new IllegalArgumentException("Invalid product data");
            }

            for (int quantity : sales[i]) {
                if (quantity < 0) {
                    throw new IllegalArgumentException(
                            "Sales cannot be negative");
                }
            }
        }

        this.productNames = productNames.clone();
        this.sales = new int[sales.length][];

        for (int i = 0; i < sales.length; i++) {
            this.sales[i] = sales[i].clone();
        }
    }

    @Override
    public int GetTotalProductsSold() {
        int total = 0;

        for (int[] sale : sales) {
            for (int col = 0; col < sale.length; col++) {
                total += sale[col];
            }
        }

        return total;
    }

    @Override
    public double GetAverageProductSold() {
        int count = 0;

        for (int[] productSales : sales) {
            count += productSales.length;
        }

        return (double) GetTotalProductsSold() / count;
    }

    @Override
    public String GetMostPopularProduct() {
        int highestTotal = -1;
        String popularProduct = "";

        for (int row = 0; row < sales.length; row++) {
            int productTotal = 0;

            for (int col = 0; col < sales[row].length; col++) {
                productTotal += sales[row][col];
            }

            if (productTotal > highestTotal) {
                highestTotal = productTotal;
                popularProduct = productNames[row];
            }
        }

        return popularProduct;
    }

   
}


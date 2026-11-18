
package com.mycompany.st10474705_prog6112_exam;


public class PrintProduct {

    private final Product product;

    public PrintProduct(Product product) {
        this.product = product;
    }

    public void printTotalProductSales() {
        System.out.println(
                "TOTAL PRODUCT SALES: " +
                product.GetTotalProductsSold());
    }

    public void printAverageProductSales() {
        System.out.printf(
                "AVERAGE PRODUCT SALES: %.2f%n",
                product.GetAverageProductSold());
    }

    public void printMostPopularProductSale() {
        System.out.println(
                "MOST POPULAR PRODUCT: " +
                product.GetMostPopularProduct());
    }

    public void printReport() {
        System.out.println();
        System.out.println("PRODUCT SALES REPORT - 2026");
        System.out.println(
                "****************************************");

        printTotalProductSales();
        printAverageProductSales();
        printMostPopularProductSale();
    }
}


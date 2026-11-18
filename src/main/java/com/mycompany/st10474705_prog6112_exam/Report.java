
package com.mycompany.st10474705_prog6112_exam;


import java.util.Scanner;

public class Report {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            String[] products = {
                "Cozy Nights Monarch",
                "Restonic Barbados",
                "Sealy Phuket"
            };
            
            int[][] sales = new int[3][3];
            
            for (int row = 0; row < products.length; row++) {
                
                for (int col = 0; col < 3; col++) {
                    
                    while (true) {
                        System.out.print(
                                "Enter number of sales for month " +
                                        (col + 1) + " for " +
                                        products[row] + " mattress: ");
                        
                        if (input.hasNextInt()) {
                            int quantity = input.nextInt();
                            
                            if (quantity >= 0) {
                                sales[row][col] = quantity;
                                break;
                            }
                        } else {
                            input.next();
                        }
                        
                        System.out.println(
                                "Please enter a non-negative whole number.");
                    }
                }
                
                System.out.println();
            }
            
            Product product = new ST10474705_PROG6112_exam(products, sales) {};
            
            PrintProduct report = new PrintProduct(product);
            
            report.printReport();
        }
    }
}


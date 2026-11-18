
package com.mycompany.st10474705_prog6112_exam;

import java.util.Scanner;


public class ST10474705_PROG6112_exam {

    public static void main(String[] args) {
        
        try (Scanner input = new Scanner(System.in)) {
            String[] products  = {"Cozy Nights Monarch mattress",
                "Restonic Barbados Matress",
                "Sealy Phuket mattress"};
            
            int[][] sales = new int[3][3];
            
            int totalsales = 0;
            int highestsales = 0;
            int popularProduct = 0;
            
            for (int i = 0; i < products.length; i++){
                
                for (int j = 0; j<3; j++){ 
                    
                    System.out.println("Enter number of sales for month"
                            + (j+1) + " for " + products[i]+ ":");

                    sales[i][j] = input.nextInt();
                }
                System.out.println();
            }
            
            
            int[] producttotals = new int[3];
            for (int i = 0; i<products.length; i++){
                
                for (int j = 0; j < 3; j++){
                    
                    producttotals[i] += sales[i][j];
                    
                    totalsales += sales[i][j];
                    
                    if (producttotals[i] > highestsales){
                        
                        highestsales=producttotals[i];
                        
                        popularProduct = i;}
                }
            }
            
            double averagesales = totalsales / 9.0;
            
            System.out.println("\nProdusct sales report - 2026");
            System.out.println("**********************************************");
            System.out.println(" Total product sales: " + totalsales);
            System.out.println("Average product sales: " + averagesales);
            System.out.println("Most popular product: " + products[popularProduct] + "(" + highestsales + ")");
        }
    }
}

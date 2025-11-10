/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Application2;

public class SalesProcessor {
    
    public static int calculateTotalSales(int[][] data) {
        int total = 0;
        for (int[] year : data) {
            for (int sale : year) {
                total += sale;
            }
        }
        return total;
    }
    
    public static double calculateAverageSales(int[][] data) {
        int total = calculateTotalSales(data);
        int count = 0;
        for (int[] year : data) {
            count += year.length;
        }
        return (double) total / count;
    }
    
    public static int countSalesOverLimit(int[][] data, int limit) {
        int count = 0;
        for (int[] year : data) {
            for (int sale : year) {
                if (sale > limit) {
                    count++;
                }
            }
        }
        return count;
    }
    
    public static int countSalesUnderLimit(int[][] data, int limit) {
        int count = 0;
        for (int[] year : data) {
            for (int sale : year) {
                if (sale <= limit) {
                    count++;
                }
            }
        }
        return count;
    }
}

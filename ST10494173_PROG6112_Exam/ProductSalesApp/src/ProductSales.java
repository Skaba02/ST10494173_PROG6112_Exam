/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
public class ProductSales implements IProduct {

    @Override
    public int TotalSales(int[][] productSales) {
        int total = 0;
        for (int[] year : productSales) {
            for (int s : year) total += s;
        }
        return total;
    }

    @Override
    public double AverageSales(int[][] productSales) {
        int total = TotalSales(productSales);
        int count = 0;
        for (int[] year : productSales) count += year.length;
        return (double) total / count;
    }

    @Override
    public int MaxSale(int[][] productSales) {
        int max = Integer.MIN_VALUE;
        for (int[] year : productSales) {
            for (int s : year) if (s > max) max = s;
        }
        return max;
    }

    @Override
    public int MinSale(int[][] productSales) {
        int min = Integer.MAX_VALUE;
        for (int[] year : productSales) {
            for (int s : year) if (s < min) min = s;
        }
        return min;
    }

    // extra helper: count over/under limit (inclusive counts as under if you want)
    public int countOverLimit(int[][] productSales, int limit) {
        int c = 0;
        for (int[] year : productSales) {
            for (int s : year) if (s > limit) c++;
        }
        return c;
    }

    public int countUnderOrEqualLimit(int[][] productSales, int limit) {
        int c = 0;
        for (int[] year : productSales) {
            for (int s : year) if (s <= limit) c++;
        }
        return c;
    }
}

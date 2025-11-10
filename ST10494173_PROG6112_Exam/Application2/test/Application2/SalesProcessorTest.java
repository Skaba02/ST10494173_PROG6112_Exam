/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Application2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SalesProcessorTest {
    
    int[][] salesData = {
        {300, 150, 700},
        {250, 200, 600}
    };
    int salesLimit = 500;

    @Test
    public void testCalculateTotalSales() {
        int expected = 2200;
        int result = SalesProcessor.calculateTotalSales(salesData);
        assertEquals(expected, result, "Total sales should be 2200");
    }

    @Test
    public void testCalculateAverageSales() {
        double expected = 366.66;
        double result = SalesProcessor.calculateAverageSales(salesData);
        assertEquals(expected, result, 0.1, "Average sales should be around 366.6");
    }

    @Test
    public void testCountSalesOverLimit() {
        int expected = 2;
        int result = SalesProcessor.countSalesOverLimit(salesData, salesLimit);
        assertEquals(expected, result, "There should be 2 sales over the limit");
    }

    @Test
    public void testCountSalesUnderLimit() {
        int expected = 4;
        int result = SalesProcessor.countSalesUnderLimit(salesData, salesLimit);
        assertEquals(expected, result, "There should be 4 sales under or equal to the limit");
    }
}

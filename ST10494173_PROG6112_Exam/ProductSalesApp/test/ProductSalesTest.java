/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProductSalesTest {

    private ProductSales ps;
    private int[][] sampleData;

    @Before
    public void setUp() {
        ps = new ProductSales();
        // Data matches the assignment: Year1: 300,150,700  Year2: 250,200,600
        sampleData = new int[][] {
            {300, 150, 700},
            {250, 200, 600}
        };
    }

    @Test
    public void testTotalSales() {
        int expected = 2200;
        int actual = ps.TotalSales(sampleData);
        assertEquals("Total sales should be 2200", expected, actual);
    }

    @Test
    public void testAverageSales() {
        // average 2200 / 6 = 366.666...
        double actual = ps.AverageSales(sampleData);
        // Use small delta for floating point comparisons
        assertEquals("Average sales approx 366.6667", 366.6666667, actual, 1e-6);
    }

    @Test
    public void testMaxSale() {
        assertEquals("Max should be 700", 700, ps.MaxSale(sampleData));
    }

    @Test
    public void testMinSale() {
        assertEquals("Min should be 150", 150, ps.MinSale(sampleData));
    }

    @Test
    public void testCountOverLimit() {
        // with limit 300, over are 700 and 600 => 2
        int limit = 300;
        assertEquals("Count over limit(300) should be 2", 2, ps.countOverLimit(sampleData, limit));
    }

    @Test
    public void testCountUnderOrEqualLimit() {
        // with limit 300, values <= 300 are 300,150,250,200 => 4
        int limit = 300;
        assertEquals("Count under or equal to 300 should be 4", 4, ps.countUnderOrEqualLimit(sampleData, limit));
    }

    // Optional: test single-element arrays and edge cases
    @Test
    public void testSingleValue() {
        int[][] single = {{42}};
        assertEquals(42, ps.TotalSales(single));
        assertEquals(42.0, ps.AverageSales(single), 1e-9);
        assertEquals(42, ps.MaxSale(single));
        assertEquals(42, ps.MinSale(single));
    }
}

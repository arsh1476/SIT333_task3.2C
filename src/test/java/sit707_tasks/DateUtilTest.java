package sit707_tasks;

import java.util.Random;

import org.junit.Assert;
import org.junit.Test;

/**
 * @author 
 */
public class DateUtilTest {

    @Test
    public void testStudentIdentity() {
        String studentId = "225145482"; 
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Arsh"; 
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testMaxJanuary31ShouldIncrementToFebruary1() {
        // January max boundary area: max+1
        DateUtil date = new DateUtil(31, 1, 2024);
        System.out.println("january31ShouldIncrementToFebruary1 > " + date);

        date.increment();

        System.out.println(date);

        Assert.assertEquals(2, date.getMonth());
        Assert.assertEquals(1, date.getDay());
    }

    @Test
    public void testMaxJanuary31ShouldDecrementToJanuary30() {
        // January max boundary area: max-1
        DateUtil date = new DateUtil(31, 1, 2024);
        System.out.println("january31ShouldDecrementToJanuary30 > " + date);

        date.decrement();

        System.out.println(date);

        Assert.assertEquals(30, date.getDay());
        Assert.assertEquals(1, date.getMonth());
    }

    @Test
    public void testNominalJanuary() {
        int rand_day_1_to_31 = 1 + new Random().nextInt(31);

        DateUtil date = new DateUtil(rand_day_1_to_31, 1, 2024);

        System.out.println("testJanuaryNominal > " + date);

        date.increment();

        System.out.println(date);
    }

    /*
     * January minimum boundary tests
     */

    @Test
    public void testMinJanuary1ShouldIncrementToJanuary2() {

        DateUtil date = new DateUtil(1, 1, 2024);

        System.out.println("testMinJanuary1ShouldIncrementToJanuary2 > " + date);

        date.increment();

        System.out.println(date);

        Assert.assertEquals(2, date.getDay());
        Assert.assertEquals(1, date.getMonth());
    }

    @Test
    public void testMinJanuary1ShouldDecrementToDecember31() {

        DateUtil date = new DateUtil(1, 1, 2024);

        System.out.println("testMinJanuary1ShouldDecrementToDecember31 > " + date);

        date.decrement();

        System.out.println(date);

        Assert.assertEquals(31, date.getDay());
        Assert.assertEquals(12, date.getMonth());
        Assert.assertEquals(2023, date.getYear());
    }

    /*
     * Equivalence Class Tests
     */

    // D1: Days between 1-28
    @Test
    public void testDayBetween1And28() {

        DateUtil date = new DateUtil(15, 5, 2024);

        date.increment();

        Assert.assertEquals(16, date.getDay());
        Assert.assertEquals(5, date.getMonth());
    }

    // D2: Day 29 in leap year February
    @Test
    public void testLeapYearFebruary29Increment() {

        DateUtil date = new DateUtil(29, 2, 2024);

        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(3, date.getMonth());
    }

    // D3: Day 30 in a 30-day month
    @Test
    public void testApril30IncrementToMay1() {

        DateUtil date = new DateUtil(30, 4, 2024);

        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(5, date.getMonth());
    }

    // D4: Day 31 in a 31-day month
    @Test
    public void testMarch31IncrementToApril1() {

        DateUtil date = new DateUtil(31, 3, 2024);

        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(4, date.getMonth());
    }

    // February in non-leap year
    @Test
    public void testNonLeapYearFebruary28Increment() {

        DateUtil date = new DateUtil(28, 2, 2023);

        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(3, date.getMonth());
    }

    // February in leap year
    @Test
    public void testLeapYearFebruary28Increment() {

        DateUtil date = new DateUtil(28, 2, 2024);

        date.increment();

        Assert.assertEquals(29, date.getDay());
        Assert.assertEquals(2, date.getMonth());
    }

    // 30-day month decrement
    @Test
    public void testMay1DecrementToApril30() {

        DateUtil date = new DateUtil(1, 5, 2024);

        date.decrement();

        Assert.assertEquals(30, date.getDay());
        Assert.assertEquals(4, date.getMonth());
    }

    // 31-day month decrement
    @Test
    public void testAugust1DecrementToJuly31() {

        DateUtil date = new DateUtil(1, 8, 2024);

        date.decrement();

        Assert.assertEquals(31, date.getDay());
        Assert.assertEquals(7, date.getMonth());
    }

    // End of year increment
    @Test
    public void testDecember31IncrementToJanuary1() {

        DateUtil date = new DateUtil(31, 12, 2024);

        date.increment();

        Assert.assertEquals(1, date.getDay());
        Assert.assertEquals(1, date.getMonth());
        Assert.assertEquals(2025, date.getYear());
    }

    // Beginning of year decrement
    @Test
    public void testJanuary1DecrementToPreviousYear() {

        DateUtil date = new DateUtil(1, 1, 2024);

        date.decrement();

        Assert.assertEquals(31, date.getDay());
        Assert.assertEquals(12, date.getMonth());
        Assert.assertEquals(2023, date.getYear());
    }
}
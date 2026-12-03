
package Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import pos.SalesReport;

class POS_salesReport {

    private SalesReport report;

    @BeforeEach
    void setUp() {
        report = new SalesReport();
    }

    @Test
    void testEmptyGrossRevenue() {
        assertEquals(0.0, report.calculateGrossRevenue());
    }

    @Test
    void testEmptyRefunds() {
        assertEquals(0.0, report.calculateRefunds());
    }


	@ParameterizedTest
	@ValueSource(doubles = {10.0, 40.0, 100.0, 250.0})
	void testSingleRefund(double amount) {
	
	    report.recordRefund(amount, LocalDate.of(2026, 11, 3));
	
	    assertEquals(amount, report.calculateRefunds(), 0.001);
	}


    @Test
    void testMultipleRefunds() {
        report.recordRefund(40.0, LocalDate.of(2026, 11, 3));
        report.recordRefund(60.0, LocalDate.of(2026, 11, 3));

        assertEquals(100.0, report.calculateRefunds());
    }

    @Test
    void testNetRevenueAfterRefund() {
        report.recordRefund(40.0, LocalDate.of(2026, 11, 3));

        assertEquals(-40.0, report.calculateNetRevenue());
    }

    @Test
    void testDailyReportRefundDate() {
        report.recordRefund(40.0, LocalDate.of(2026, 11, 3));
        report.recordRefund(60.0, LocalDate.of(2026, 11, 4));

        String dailyReport =
                report.getDailyReportText(LocalDate.of(2026, 11, 3));

        assertTrue(dailyReport.contains("Date: 2026-11-03"));
        assertTrue(dailyReport.contains("Refunds: $40.00"));
        assertTrue(dailyReport.contains("Net Revenue: $-40.00"));
    }

    @Test
    void testTotalReportDate() {
        String totalReport = report.getReportText();

        assertTrue(totalReport.contains(
                "Date: " + LocalDate.now()));
    }

    @Test
    void testInvalidRefundAmount() {
        report.recordRefund(-10.0, LocalDate.now());
        report.recordRefund(0.0, LocalDate.now());

        assertEquals(0.0, report.calculateRefunds(), 0.001);
    }
}

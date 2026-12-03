package pos;
import java.time.LocalDate;
import java.util.ArrayList;

import ecs100.UI;
/**
 * @author yunian
 * Records sales and refunds and generates sales reports.
 */
public class SalesReport {
	private ArrayList<Payment> payments = new ArrayList<>();
	private ArrayList<Double> refundAmounts = new ArrayList<>();//每次退款多少钱
	private ArrayList<LocalDate> refundDates = new ArrayList<>();//每次退款发生在哪一天
	
    
    
    /**
     * Adds a completed payment to the report.
     *
     * @param payment the completed payment
     */
    public void recordSale(Payment payment) {
        if (payment != null && payment.getPaymentDate() != null && !payments.contains(payment)) {
            payments.add(payment);
        }
    }
    
    /**
     * Records a successful refund.
     *
     * @param amount the refunded amount
     * @param date the refund date
     */
    public void recordRefund(double amount, LocalDate date) {
        if (amount > 0 && date != null) {
            refundAmounts.add(amount);
            refundDates.add(date);
        }
    }

    /**
     * Calculates gross revenue for all recorded payments.
     *
     * @return total gross revenue
     */
    public double calculateGrossRevenue() {
        double total = 0;

        for (Payment p : payments) {
            total += p.getAmount();
        }

        return total;
    }
    
    /**
     * Calculates net revenue after refunds.
     *
     * @return total net revenue
     */
    public double calculateNetRevenue() {
        return calculateGrossRevenue() - calculateRefunds();
    }
    
    /**
     * Calculates the total refunded amount.
     *
     * @return total refunds
     */
    public double calculateRefunds() {
        double total = 0;

        for (double amount : refundAmounts) {
            total += amount;
        }

        return total;
    }
    /**
     * Displays the report for all recorded payments.
     */
    public void report() {
        UI.println(getReportText());
    }

    
    /**
     * Displays the sales report for a selected date.
     *
     * @param date the date to report
     */
    public void reportByDate(LocalDate date) {
        UI.println(getDailyReportText(date));
    }


	/**
	 * Returns the daily sales report as text.
	 *
	 * @param date the selected date
	 * @return the daily report content
	 */
	public String getDailyReportText(LocalDate date) {
	    double gross = 0;
	    double refunds = 0;
	
	    // Calculate sales for the selected date
	    for (Payment p : payments) {
	        if (date.equals(p.getPaymentDate())) {
	            gross += p.getAmount();
	        }
	    }
	
	    // Calculate refunds for the selected date
	    for (int i = 0; i < refundAmounts.size(); i++) {
	        if (date.equals(refundDates.get(i))) {
	            refunds += refundAmounts.get(i);
	        }
	    }
	
	    return String.format(
	        "=== Daily Sales Report ===%n" +
	        "Date: %s%n" +
	        "Gross Revenue: $%.2f%n" +
	        "Refunds: $%.2f%n" +
	        "Net Revenue: $%.2f%n",
	        date, gross, refunds, gross - refunds
	    );
	}


	/**
	 * Returns the total sales report as text.
	 *
	 * @return the report content
	 */
	public String getReportText() {
	    LocalDate today = LocalDate.now();
	
	    return String.format(
	        "=== Total Sales Report ===%n" +
	        "Date: %s%n" +
	        "Gross Revenue: $%.2f%n" +
	        "Refunds: $%.2f%n" +
	        "Net Revenue: $%.2f%n",
	        today,
	        calculateGrossRevenue(),
	        calculateRefunds(),
	        calculateNetRevenue()
	    );
	}


}
package pos;

import java.time.LocalDate;

/**
 * Represents a payment in the POS system.
 * It handles payment confirmation, receipts, refunds and stock restoration.
 * @author Tilson
 * @version 1.0
 * @since 1.0
 */
public class Payment {

    private int paymentId;
    private double amount;
    private String paymentType;
    private String status;
    private LocalDate paymentDate;
    private LocalDate refundDate;

    /**
     * Creates a new payment.
     *
     * @param paymentId   the ID of the payment
     * @param amount      the payment amount
     * @param paymentType the type of payment
     * @param status      the current payment status
     */
    public Payment(int paymentId, double amount, String paymentType, String status) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentType = paymentType;
        this.status = status;
    }

    /**
     * Gets the payment amount.
     *
     * @return the payment amount
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Gets the current payment status.
     *
     * @return the payment status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Gets the payment date.
     *
     * @return the payment date
     */
    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    /**
     * Gets the refund date.
     *
     * @return the refund date
     */
    public LocalDate getRefundDate() {
        return refundDate;
    }

    /**
     * Confirms the payment and records the payment date.
     */
    public void confirmPayment() {
        status = "completed";
        paymentDate = LocalDate.now();
    }

    /**
     * Generates a receipt for the payment.
     *
     * @return the receipt information
     */
    public String generateReceipt() {
        return "Payment:" + paymentId
                + "\nAmount:" + amount
                + "\nPayment Type:" + paymentType
                + "\nStatus:" + status;
    }

    /**
     * Refunds a completed payment and records the refund date.
     *
     * @return true if the refund is successful, otherwise false
     */
    public boolean refunds() {
        if (status.equals("completed")) {
            status = "refunded";
            refundDate = LocalDate.now();
            return true;
        }

        return false;
    }

    /**
     * Restores product stock after a successful refund.
     *
     * @param product        the product to restore
     * @param refundQuantity the quantity to add back to stock
     * @return true if the stock is restored, otherwise false
     */
    public boolean restore(Product product, int refundQuantity) {
        if (status.equals("refunded")) {
            product.increaseStock(refundQuantity);
            return true;
        }

        return false;
    }
}

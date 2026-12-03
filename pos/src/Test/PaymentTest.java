package Test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import pos.Payment;

public class PaymentTest {

	@Test
	void testConfirmPayment() {
		Payment payment = new Payment(1, 10.0, "Cash", "pending");
		payment.confirmPayment();
		assertEquals("completed", payment.getStatus());
	}

	@Test
	void testRefund() {
		Payment payment = new Payment(2, 20.0, "Card", "pending");
		payment.confirmPayment();
		boolean result = payment.refunds();
		assertTrue(result);
		assertEquals("refunded", payment.getStatus());
	}

	@Test
	void testCannotRefundTwice() {
		Payment payment = new Payment(3, 30.0, "Cash", "pending");
		payment.confirmPayment();
		payment.refunds();
		boolean secondResult = payment.refunds();
		assertFalse(secondResult);
	}
}

package absatractionPractise;

public class Main {

	public static void main(String args[]) {

		Payment payment = new UPIPayment();

		payment.showTransactionDetails(20);

//		Anonymous Inner Class we can instantiate obj od absatract class
		Payment p = new Payment() {

			@Override
			void makePayment() {
				System.out.println("Payment Done");
			}

		};

		p.makePayment();
	}

}

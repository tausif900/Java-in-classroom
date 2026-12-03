package absatractionPractise;

public class Main {

	public static void main(String args[]) {

		Payment payment = new UPIPayment();

		payment.showTransactionDetails(20);

		Payment p = new Payment() {

			@Override
			void makePayment() {
				System.out.println("Payment Done");
			}

		};

		p.makePayment();
	}

}

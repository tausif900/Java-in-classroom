package absatractionPractise;

public abstract class Payment {

	public int amount;

	public int transactionId;

	abstract void makePayment();

	public void showTransactionDetails(int transactionId) {
		this.transactionId = transactionId;
		System.out.println("Your transaction Id is: " + transactionId);
	}

}

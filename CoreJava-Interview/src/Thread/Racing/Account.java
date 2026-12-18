package Thread.Racing;

public class Account {

	private int balance = 0;

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	public void deposit(String name, int amount) {

//		int total = getBalance() + amount;
//		setBalance(total);
//		System.out.println(name + " " + getBalance());

		synchronized (this) { // Ek time par sirf ek thread hi is block ke andar aa sakta hai.
			int total = getBalance() + amount;
			setBalance(total);
			System.out.println(name + " " + getBalance());
		}
	}

}

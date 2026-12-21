package Thread.Racing;

public class Racing extends Thread {

	String name = null;

	public Account acc = new Account();

	public Racing(String name) {
		this.name = name;
	}

	@Override
	public void run() {
		for (int i = 1; i <= 5; i++) {
			acc.deposite(name, 1000);
		}
	}

}

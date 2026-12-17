package Thread;

public class TestRunnable {

	public static void main(String[] args) {

		Thread t1 = new Thread(new ByRunabble("Mehreen"));
		Thread t2 = new Thread(new ByRunabble("Ansari"));

		t1.start();
		t2.start();
	}

}

package Thread;

public class TestJoinThread {

	public static void main(String[] args) {

		JoinThread t1 = new JoinThread("Mehreen");
		JoinThread t2 = new JoinThread("Noshi");

		t1.start();

		try {
			t1.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		t2.start();

	}

}

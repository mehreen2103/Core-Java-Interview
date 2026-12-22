package Thread;

public class TestJoinThread {

	public static void main(String[] args) {

		JoinThread t1 = new JoinThread("Mehreen");
		JoinThread t2 = new JoinThread("Noshi");

		t1.start();

		try {
			t1.join();  // Main thread yahin ruk jayega jab tak t1 complete nahi ho jata.
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		t2.start();

	}

}
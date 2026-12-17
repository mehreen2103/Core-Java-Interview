package Thread;

public class TestByThread {

	public static void main(String[] args) {

		ByThread t1 = new ByThread("Mehreen");
		ByThread t2 = new ByThread("Ansari");

		t1.start();
		t2.start();
	}
}

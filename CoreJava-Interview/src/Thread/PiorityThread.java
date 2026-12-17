package Thread;

public class PiorityThread extends Thread {

	String name = null;

	public PiorityThread(String name) {
		this.name = name;

	}

	@Override
	public void run() {
		for (int i = 1; i <= 5; i++) {
			System.out.println(i + " = " + name);
		}
	}

}
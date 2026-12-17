package Thread;

public class ByThread extends Thread {

	String name = null;

	public ByThread(String name) {
		this.name = name;
	}

	@Override
	public void run() {
		for (int i = 1; i <= 5; i++) {

			System.out.println(i + " = " + name);
		}
	}
}

//- start() naya thread create karta hai aur run() ko automatically call karta hai.
//- run() ko directly call karne par naya thread nahi banta.
//- Ek se jyada threads ka output fix nahi hota, kyunki execution Thread Scheduler par depend karta hai.
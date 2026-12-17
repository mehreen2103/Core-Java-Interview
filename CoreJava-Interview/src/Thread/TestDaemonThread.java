package Thread;

public class TestDaemonThread {

	public static void main(String[] args) {

		DaemonThread t1 = new DaemonThread("Daemon Thread");

		t1.setDaemon(true);
		t1.start();

		for (int i = 1; i <= 5; i++) {

			try {
				Thread.sleep(100);
				
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			System.out.println(i + " main Thread");
		}
	}

}
//- Daemon Thread background me chalne wala thread hota hai.
//- Ye User Thread ki help karta hai.
//- setDaemon(true) start() se pehle call karna zaroori hai.
//- Agar sirf Daemon Threads bachi ho, to JVM unhe automatically terminate kar deti hai.
//- while(true) hone ke baad bhi program terminate ho jata hai kyunki Daemon Thread JVM ko alive nahi rakhta.
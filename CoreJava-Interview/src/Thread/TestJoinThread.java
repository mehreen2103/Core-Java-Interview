package Thread;

//join() current thread ko wait karwata hai 
//jab tak jis thread par join() lagaya hai,
//woh apna kaam complete na kar de.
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

//- join() method Thread class ka method hai.
//- join() current thread ko wait karwata hai.
//- Jab tak jis thread par join() lagaya hai woh complete nahi hota, tab tak agla code execute nahi hota.
//- join() se threads ko sequence/order me execute karwa sakte hain.
//- join() InterruptedException throw karta hai, isliye ise try-catch ya throws ke saath use karna padta hai.

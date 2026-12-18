package Thread.Racing;

public class TestRacing {

	public static void main(String[] args) {

		Racing t1 = new Racing("Mehreen");

		Racing t2 = new Racing("Noshi");

		t1.start();
		t2.start();
	}

	/*
	 * Sir,
	 * 
	 * jab multiple threads same shared data ko ek saath access ya modify karte hain
	 * aur result unke execution timing par depend karta hai, us situation ko race
	 * condition kehte hain.
	 */

}

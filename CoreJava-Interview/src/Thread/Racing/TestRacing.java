package Thread.Racing;

public class TestRacing {

	public static void main(String[] args) {

		Racing t1 = new Racing("Mehreen");

		Racing t2 = new Racing("Noshi");

		t1.start();
		t2.start();
	}
	
}
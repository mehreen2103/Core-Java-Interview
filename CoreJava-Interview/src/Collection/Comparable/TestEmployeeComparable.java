package Collection.Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestEmployeeComparable {

	public static void main(String[] args) {

		List list = new ArrayList();

		list.add(new Employee(1, "A", "BCA"));
		list.add(new Employee(2, "A", "BCA"));
		list.add(new Employee(3, "B", "BPT"));
		list.add(new Employee(4, "C", "BBA"));

		Collections.sort(list);
//		 Collections.shuffle(list);

		for (Object o : list) {

			System.out.println(o);
		}
	}

}
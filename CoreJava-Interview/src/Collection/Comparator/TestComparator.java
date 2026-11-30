package Collection.Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestComparator {

	public static void main(String[] args) {

		List list = new ArrayList();

		list.add(new Employee(1, "A", 50000));
		list.add(new Employee(2, "B", 33000));
		list.add(new Employee(3, "E", 40000));
		list.add(new Employee(4, "D", 50000));

		System.out.println("---------By Name-------------");

		EmployeeShortByName byName = new EmployeeShortByName();

		Collections.sort(list, byName);

		for (Object o : list) {
			System.out.println(o);
		}

		System.out.println("==========By Id Name Salary==========");

		EmployeeShortByIdNameSalary byINS = new EmployeeShortByIdNameSalary();

		Collections.sort(list, byINS);

		for (Object o : list) {
			System.out.println(o);
		}

		System.out.println("-----------By ID Name-----------");

		EmployeeShortByIdName byIN = new EmployeeShortByIdName();

		Collections.sort(list, byIN);

		for (Object o : list) {
			System.out.println(o);
		}

	}
}

package IO.Serialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestEmployee {

	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {

		Employee e = new Employee(1, "Mehreen");

		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("D://io//employee.txt"));

		out.writeObject(e);

		out.close();

		System.out.println("ObjectSerializable Successfull");

		ObjectInputStream in = new ObjectInputStream(new FileInputStream("D://io//employee.txt"));

		System.out.println(in.readObject());

		in.close();

	}

}
//Externalization me hum khud decide karte hain ki 
//object ka kaunsa data file me save hoga aur kaise read hoga.

//- writeExternal() → Object ko file me likhne ke liye.
//- readExternal() → File se object ko read karne ke liye.

//transient variable bhi save ho sakta hai agar 
//usse writeExternal() me manually write kiya ho.
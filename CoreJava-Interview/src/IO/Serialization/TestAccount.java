package IO.Serialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestAccount {

	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {

		Account a = new Account("Mehreen", 10000);

		System.out.println("Before Serilization = " + a);

		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("D://io//account.txt"));

		out.writeObject(a);

		System.out.println(out);

		out.close();

		ObjectInputStream in = new ObjectInputStream(new FileInputStream("D:\\io\\account.txt"));

		System.out.println(in.readObject());

		in.close();

	}
}

//1. Serialization - Object → File
//- Method: writeObject()
//2. Deserialization - File → Object
//- Method: readObject()
//3. Serializable
//- Marker Interface hai.
//- Isme koi method nahi hota.
//- Sirf JVM ko batata hai ki object serialize ho sakta hai.


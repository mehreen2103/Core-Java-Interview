package IO;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ReadWritePrimetiveData {
	
	public static void main(String[] args) throws Exception {
		
//		primitive.txt file banegi.
//		Note: Is file ko Notepad me khologe to readable text nahi dikhega,
//		kyunki DataOutputStream data ko binary format me store karta hai.

		DataOutputStream out = new DataOutputStream(new FileOutputStream("D:\\io\\primitive.txt"));

		out.writeInt(1);
		out.writeDouble(1.1);
		out.writeBoolean(true);
		out.writeChar('A');

		out.close();

		DataInputStream in = new DataInputStream(new FileInputStream("D:\\io\\primitive.txt"));

		System.out.println(in.readInt());
		System.out.println(in.readDouble());
		System.out.println(in.readBoolean());
		System.out.println(in.readChar());
 
		in.close();
	}

}
//- DataOutputStream → Primitive data ko file me write karta hai.
//- DataInputStream → Primitive data ko file se read karta hai.
//- writeInt() → Integer write karta hai.
//- writeDouble() → Double write karta hai.
//- writeBoolean() → Boolean write karta hai.
//- writeChar() → Character write karta hai.
//- readInt(), readDouble(), readBoolean(), readChar() → Same order me data read karte hain.
//- Important: Data ko jis order me write karte ho, usi order me read karna padta hai, warna error aa sakti hai.
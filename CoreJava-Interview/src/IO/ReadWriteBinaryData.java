package IO;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ReadWriteBinaryData {
	
	public static void main(String[] args) throws Exception {

		FileInputStream in = new FileInputStream("D:\\io\\hermoine.jpg");

		FileOutputStream out = new FileOutputStream("D:\\io\\ginni.jpg");

		int ch = in.read();

		while (ch != -1) {

			System.out.println((char) ch);

			out.write(ch);

			ch = in.read();
		}
		
		in.close();
		out.close();
	}
}

//- FileInputStream → Binary file read karta hai.
//- FileOutputStream → Binary file write karta hai.
//- read() → Ek-ek byte read karta hai.
//- write() → Byte ko file me write karta hai.
//- -1 → End of File (EOF).
//- close() → Streams close karta hai.
//- Ye program binary data (image, pdf, audio, video) copy karne ke liye use hota hai.
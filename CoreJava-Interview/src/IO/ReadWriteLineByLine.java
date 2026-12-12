package IO;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReadWriteLineByLine {

	public static void main(String[] args) throws IOException {

		BufferedReader reader = new BufferedReader(new FileReader("D:\\io\\keyboard.txt"));

		BufferedWriter writer = new BufferedWriter(new FileWriter("D:\\io\\output.txt"));
		
		String line = reader.readLine();

		while (line != null) {
			System.out.println(line);

			writer.write(line);
			writer.newLine();

			line = reader.readLine();

		}

		reader.close();
		writer.close();
	}

}

//- BufferedReader → Line by line file read karta hai.
//- BufferedWriter → Line by line file write karta hai.
//- readLine() → Ek line read karta hai.
//- matches() → Email valid hai ya nahi check karta hai.
//- newLine() → Nayi line me write karta hai.
//- null → End of File (EOF).
//- close() → Streams close karta hai.
//- Ye program sirf valid email IDs ko filter karke dusri file me save karta hai.
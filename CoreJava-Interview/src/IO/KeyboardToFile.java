package IO;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class KeyboardToFile {
	
	public static void main(String[] args) throws IOException {
		
		Scanner sc = new Scanner(System.in);
		
		FileWriter writer = new FileWriter("D:\\io\\Keyboard.txt");
		
		System.out.println("Enter your text: ");
		
		String data = sc.nextLine();
		
		writer.write(data);
		
		writer.close();
		sc.close();
		
		System.out.println("Data Written successfuly.");
	}

}

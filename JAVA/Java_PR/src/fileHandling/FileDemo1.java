package fileHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileDemo1 {

	public static void main(String[] args) throws IOException {
		
			try {
				FileOutputStream fos = new FileOutputStream("file.txt");
				fos.write(10);
				FileInputStream fis = new FileInputStream("file.txt");
				fis.read();
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			
		
	}

}

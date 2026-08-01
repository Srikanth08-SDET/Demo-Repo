package ioPackExamples;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class FileReaderExample1 {

	public static void main(String[] args) throws Exception {

		File f = new File("Tollywood Actress Names.txt");
		
		if(! f.exists()) {
			f.createNewFile();
		}
		
		else {
			System.out.println("File Already Exist");
		}
		
		FileWriter fw = new FileWriter(f); 
		
		fw.write("Nani");
		fw.write("Sheelu");
		fw.write("Kannaiah");
		fw.flush();
		fw.close();
		
		FileReader fr = new FileReader(f);
	
		int i;
		while ((i = fr.read()) !=-1) {
//			System.out.println((char) i);
			System.out.print((char) i);
		}
		
		fr.close();
	}

}

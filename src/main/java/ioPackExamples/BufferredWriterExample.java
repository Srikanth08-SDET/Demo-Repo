package ioPackExamples;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

public class BufferredWriterExample {

	public static void main(String[] args) throws Exception {

		File f = new File("StudentsNames.txt");
		
		if(!f.exists()) {
			f.createNewFile();
		}
		else {
			System.out.println("File AlreadyExist");
		}
		
		FileWriter fw = new FileWriter(f);
		
		BufferedWriter bw = new BufferedWriter(fw);
		
		bw.write("Srikanth");
		bw.newLine();
		bw.write("nanee");
		bw.newLine();
		bw.write("Sheelu");
		bw.newLine();
		bw.write("Kannaiah");
		bw.newLine();
		bw.flush();
				
		
		
		
	}

}

package ioPackExamples;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class BufferedReaderExample1 {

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
				
		Thread.sleep(5000);
		
		FileReader fr = new FileReader (f);
		
		BufferedReader br = new BufferedReader(fr);
		
		String str;
		
		while ((str = br.readLine()) != null) {
						
			System.out.println(str);
			
		}
		
		
	}

}

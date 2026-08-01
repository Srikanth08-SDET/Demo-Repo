package ioPackExamples;

import java.io.File;
import java.io.FileWriter;

public class FileWriterExample {

	public static void main(String[] args) throws Exception {

			File f = new File("HeroNames.txt");
			
			if(!f.exists()) {
				f.createNewFile();
			}
			else {
				System.out.println("File Already Exist");
			}
	
			FileWriter fw = new FileWriter(f);
	
			fw.write("PawanKalyan");
			fw.write("Chiru");
			fw.flush();
			
			fw.close();
					
	}
	

}

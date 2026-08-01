package ioPackExamples;

import java.io.File;

public class TestExample1 {

	public static void main(String[] args) throws Exception {

		File f = new File("E:\\Shareef\\JavaPractice\\IOPACKEXAMPLES\\Test.txt");
		
		if (!f.exists()) {
			
			f.createNewFile();
		}
		else {
			System.out.println("File already Exist");
		}
		
		
		File F2 = new File("E:\\Shareef\\JavaPractice\\IOPACKEXAMPLES\\Job");
		
			F2.mkdir();
	}

}

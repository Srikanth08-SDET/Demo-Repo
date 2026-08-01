package ioPackExamples;

import java.io.PrintWriter;

public class PritnWriterExample1 {

	public static void main(String[] args) throws Exception {

		PrintWriter pw = new PrintWriter("StudentsNames.txt");
		
		pw.print(true);
		pw.println();
		pw.print(9848022338L);
		pw.println();
		pw.print('S');
		
		pw.flush();
		
	}

}

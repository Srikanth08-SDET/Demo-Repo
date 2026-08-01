package javaPractice;

public class CheaterCallingEncapsulationData {

	public static void main(String[] args) {

		StudentEncapsulation std = new StudentEncapsulation();
		
		// VARIABLES KI private ANI ISTHE MAIN CLASS lo class which is created this variables and methods.
		//private ANI IVVAKA POTHE OBJECT CREATE CHESAKA KANAPADUTAIE.
		
	 	int Rno = std.getRollNo();
		long Cno = std.getContactNo();
		String Sname = std.getStundentName();
		
		System.out.println(Rno);
		System.out.println(Cno);
		System.out.println(Sname);
		
		
		
		
		
	}

}

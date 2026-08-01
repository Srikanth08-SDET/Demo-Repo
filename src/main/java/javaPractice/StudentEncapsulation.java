package javaPractice;

public class StudentEncapsulation {
	
	
	//EE VARIABLES KI private ANI ISTHE Cheaterclass class which is accessing these variables/methods ee variables kanapadavu.
	//private ANI IVVAKA POTHE OBJECT CREATE CHESAKA KANAPADUTAIE.
	
	private int rollNO = 101;
	private String stdName = "Shareef";
	private long contactNo = 9848022338L;
	
	
	
	
	public int getRollNo() {
		
		return this.rollNO;
	}

	public String getStundentName() {
		
		String name = this.stdName;
		return name;
	}
	
	public long getContactNo() {
		
		long no = this.contactNo;
		return no;
	}
	
}

package InterviewPractice;

public class RemoveExtraSpace {

	public static void main(String[] args) {

		String s = " Rem ove E  tra space ";
		
		String rem = s.trim().replaceAll("\\s+", " ");
		System.out.println(s);
		System.out.println(rem);
		
		
	}

}

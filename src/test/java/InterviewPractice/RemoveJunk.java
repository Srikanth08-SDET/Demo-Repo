package InterviewPractice;

public class RemoveJunk {

	public static void main(String[] args) {

		String s = "2343%$#@@*()_+!212323 Se#$Leni!@#123um J  ava @#$135&^%$$#@!~)";
				
				//Regular Expression: [^a-zA-Z0-9]
		
				String Rem = s.replaceAll("[^a-zA-Z0-9]", "");
				System.out.println(s);
				System.out.println(Rem);
	}

}

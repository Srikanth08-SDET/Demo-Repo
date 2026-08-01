package collectionExamples;

import java.util.ArrayList;

public class ArrayListExample1 {

	public static void main(String[] args) {

		ArrayList al = new ArrayList();
		
		al.add(10);
		al.add("Shareef");
		al.add(10);
		al.add('T');
		al.add(true); 
		
		System.out.println(al);
		System.out.println(al.get(2));
		
	}

}

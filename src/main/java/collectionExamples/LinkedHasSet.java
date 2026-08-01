package collectionExamples;

import java.util.LinkedHashSet;

public class LinkedHasSet {

	public static void main(String[] args) {

		
		LinkedHashSet lhs = new LinkedHashSet();
		
		lhs.add(10);
		lhs.add("Sharee");
		lhs.add(10);
		lhs.add('T');
		lhs.add(true);
		lhs.add(100L);
		
		System.out.println(lhs);
		
	}

}

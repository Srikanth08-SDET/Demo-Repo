package collectionExamples;

import java.util.HashSet;

public class HasSetExample1 {

	public static void main(String[] args) {

		
		HashSet hs = new HashSet();
		
		
		hs.add(10);
		hs.add("Sharee");
		hs.add(10);
		hs.add('T');
		hs.add(true);
		hs.add(100L);
		
		System.out.println(hs);
		
	}

}

package collectionExamples;

import java.util.LinkedList;

public class LinkedListExample1 {

	public static void main(String[] args) {

		LinkedList ll = new LinkedList();
		
		ll.add('T');
		ll.add('T');
		ll.add("Shareef");
		ll.add(true);
		
		ll.addFirst(10);
		
		System.out.println(ll);
		
	}

}

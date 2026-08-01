package javaPractice;

public class ChildClassForInterface implements Animal {

	
	//R.C ivvagaane it will show add un implimented methods so select that one ti will give allthe methods which are there in Animal (Interface) 
	//Parent yokka methods ni change chestunnam kaabatti @override mention cheyyali
	
	
	@Override
	public void catSound() {
		System.out.println("Meow");
	}

	@Override
	public void tigerSound() {
		System.out.println("Road");
		
	}

	@Override
	public void hourseSound() {
		System.out.println("Horse Sound");
		
	}

}

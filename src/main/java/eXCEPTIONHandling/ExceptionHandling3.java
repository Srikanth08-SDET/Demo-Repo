package eXCEPTIONHandling;

import static org.testng.Assert.assertThrows;

import com.sun.tools.javac.code.Attribute.Error;

public class ExceptionHandling3 {

	static double balance = 99.99;
	
	static double withDrawAmount = 100;
	
	public static void main(String[] args) {

		if(balance>=withDrawAmount) {
			System.out.println("Please take your amount");
		}
		
//		else {
//			System.out.println("Insufficient Balance");
//		}
		
		else {
			throw new ArithmeticException("Insufficient Balance, Please check your balance");
		}
	
		
//		ELSE PLACE LO ERROR MESSAGE VASTADI, BUT MANAKI KAAVALSINA Error MESSAGE KAVALI ANTE
//		ADI YE TYPE EXCEPTION LO ADI MENTION CHESI
//		EXCEPTIONS ANNI CLASSES YE KADA TO CALL THAT EXCEPTION WILL USE THE new KEY WORD
//		AND IN BRACES WE WILL WRITE THE OUR OWN MESSAGE WHICH WILL DISPLAY AFTER THE EXCEPTION.
//		
	}

}

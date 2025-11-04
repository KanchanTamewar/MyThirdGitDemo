package NewPackage;

public class ArithmaticOperation {

	static int num1=100;
	static int num2=20;
	static int num3=300;
	static int sum,sub,multi,div;
	
	public static int additionOfNumber() {
		return num1+num2+num3;
	}
	public static int substractionOfNumber() {
		return num1-num2;
	}
	public static int multiplicationOfNumber() {
		return num1*num2;
	}
	public static int divisionOfNumber() {
		return num1/num2;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sum=additionOfNumber();
		System.out.println("The Addition of Number:"+additionOfNumber());
		sub=substractionOfNumber();
		System.out.println("The Substraction of Number:"+substractionOfNumber());
		multi=multiplicationOfNumber();
		System.out.println("The Multiplication of Number:"+multiplicationOfNumber());
		div=divisionOfNumber();
		System.out.println("The Division of Number:"+divisionOfNumber());
	}

}

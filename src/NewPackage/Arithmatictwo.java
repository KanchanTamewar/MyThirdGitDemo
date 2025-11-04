package NewPackage;

public class Arithmatictwo {

		
		static int sum,sub,multi,div;
		
		public static void additionOfNumber(int num1,int num2) {
			sum=num1+num2;
			System.out.println("The Addition of Number:"+sum);
		}
		public static void substractionOfNumber(int num1,int num2) {
			sub=num1-num2;
			System.out.println("The Substration of Number:"+sub);
		}
		public static void multiplicationOfNumber(int num1,int num2) {
			multi=num1*num2;
			System.out.println("The Multiplication of Number:"+multi);
		}
		public static void divisionOfNumber(int num1,int num2) {
			div=num1/num2;
			System.out.println("The Division of Number:"+div);
		}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			additionOfNumber(100,100);
			substractionOfNumber(20,2);
			multiplicationOfNumber(2,10);
			divisionOfNumber(5000,5);
		}

	}

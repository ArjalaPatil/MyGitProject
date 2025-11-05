package ArithmaticOperationPackage;

public class parameterized_method_class {
	
	static int sum,sub,mul,div;
	
	public static void additionOfNumbers(int num1,int num2,int num3)
	{
		sum=num1+num2+num3;
		System.out.println("Addition of numbers:"+sum);
	}
	public static void substractionOfNumbers(int num1,int num2)
	{
		sub=num1-num2;
		System.out.println("substractionOfNumbers of numbers:"+sub);
	}
	public static void multiplicationOfNumbers(int num1,int num2)
	{
		mul=num1*num2;
		System.out.println("multiplicationOfNumbers of numbers:"+mul);
	}
	public static void divisionOfNumbers(int num1,int num2)
	{
		div=num1/num2;
		System.out.println("divisionOfNumbers of numbers:"+div);
	}
	public static void main(String[]args) {
		additionOfNumbers(10,20,30);
		substractionOfNumbers(50,30);
		multiplicationOfNumbers(6,24);
		divisionOfNumbers(50,10);
	}
}

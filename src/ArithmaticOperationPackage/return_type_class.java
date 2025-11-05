package ArithmaticOperationPackage;

public class return_type_class {
	static int num1=100;
	static int num2=30;
	static int num3=40;
	static int sum,sub,mul,div;
	
	public static int additionOfNumbers()
	{
		return num1+num2+num3;
	}
	public static int substractionOfNumbers()
	{
		return num1-num2;
	}
	public static int multiplicationOfNumbers()
	{
		return num1*num2;
	}
	public static int divisionOfNumbers()
	{
		return num1/num2;
	}
	public static void main(String[]args) {
		sum=additionOfNumbers();
		System.out.println("Addition="+additionOfNumbers());
		sum=additionOfNumbers();
		System.out.println("Substarction="+substractionOfNumbers());
		sum=additionOfNumbers();
		System.out.println("Multiplication="+multiplicationOfNumbers());
		sum=additionOfNumbers();
		System.out.println("Division="+divisionOfNumbers());
	}
}

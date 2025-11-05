package paymentPage;

public class PaymentPageClass{
	static int num1=100;
	static int num2=50;
	static int sum,sub,mul,div;
	
	public static void sumofnumbers()
	{
		sum=num1+num2;
		System.out.println("Addition of two numbers is:"+sum);
	}
	public static void substraction()
	{
		sub=num1-num2;
		System.out.println("Substraction of two numbers is:"+sub);
	}
	public static void multiplication()
	{
		mul=num1*num2;
		System.out.println("Multiplication of two numbers is:"+mul);
	}
	public static void division()
	{
		div=num1/num2;
		System.out.println("Division of two numbers is:"+div);
	}
	


public static void main(String[] args) {
	sumofnumbers();
	substraction();
	multiplication();
	division();

}

}


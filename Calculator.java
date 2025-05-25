class Calculator
{
	int number1 = 20;
	int number2 = 10;

	void add()
	{
		int ans = number1 + number2;
		System.out.println("Addition is " +ans);
	}
	void sub()
	{
		int ans = number1 - number2;
		System.out.println("Subtraction is " +ans);
	}
	void mul()
	{
		int ans = number1 * number2;
		System.out.println("Multiplication is " +ans);
	}
	void div()
	{
		int ans = number1 / number2;
		System.out.println("Division is " +ans);
	}
	public static void main(String[] a)
	{
		Calculator cal = new Calculator();
		cal.add();
		cal.sub();
		cal.mul();
		cal.div();
	}
}
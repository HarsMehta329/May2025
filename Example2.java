class Example2
{
	int bal = 1000;
	
	void debitAmt()
	{
		int bal =4000;
		bal = bal - 1000;
		//this.bal = bal - 1000;
	}
	void creditAmt()
	{
		bal = bal + 1000;
	}
	void display()
	{
		System.out.println("Now Balance is" +bal);
	}
	public static void main(String[] args)
	{
		Example2 example2 = new Example2();
		example2.creditAmt();
		example2.debitAmt();
		example2.display();
	}
}
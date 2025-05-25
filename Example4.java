class Example4
{
	int x=10;
	int y=20;
	
	void ProcessData()
	{
		int z=x+y;
		x=x+10;
		y=y+10;
	}
	void Display()
	{
		System.out.println("sum is " + x+y);
		System.out.println(x+y + "is my answer");
		System.out.println("sum is " +(x+y));
	}	
	public static void main(String[] args)
	{
		Example4 example4 = new Example4();
		example4.ProcessData();
		example4.Display();
	}
}
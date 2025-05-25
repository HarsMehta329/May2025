class Assignment1
{
	void ProcessData(int DateIndex)
	{
		if(DateIndex >=1 && DateIndex <=5)
		{
			System.out.println("WeekDay");
		}	
		else if(DateIndex == 6 || DateIndex == 7)
		{	
			System.out.println("Weekend");
		}
		else
		{
			System.out.println("invalid Number");
		}
	}
	public static void main(String[] args)
	{
		Assignment1 assignment1 = new Assignment1();
		assignment1.ProcessData(9);
	}	
}
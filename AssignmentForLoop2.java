class AssignmentForLoop2
{
	void ProcessData(int startnum, int endnum)
	{
		int count =0;
		for(int i=startnum; i<=endnum; i++)
		{
			if(i % 3 ==0 && i % 7 ==0)
			{
				System.out.println(i);
				count ++;
			}
		}
		System.out.println("Total number of Digits Modules From 3 == 0 is :" +count);
	}
	public static void main(String[] args)
	{
		AssignmentForLoop2 assignmentforloop2 = new AssignmentForLoop2();
		assignmentforloop2.ProcessData(1,100);
	}
}
class Assignment2
{

	String birthDate;
	String Address;
	int rollNo;
	
	void StudentName(String name, String middleName ,String surName)
	{
		System.out.println(name);
		System.out.println(middleName);
		System.out.println(surName);		
	}
	void StudentOtherDetails(String birthDate, String Address, int rollNo)	
	{
		System.out.println(birthDate);
		System.out.println(Address);
		System.out.println(rollNo);
	}
	public static void main(String[] args)
	{
		Assignment2 assignment2 = new Assignment2();
		assignment2.StudentName("shikha", "Amit" , "Patel");
		assignment2.StudentOtherDetails("10th AUG 1998 ", "G-809, Heaven Apartment , Baner, Pune. ",34);
	}
}
class BankDetail
{
	int balance = 5000;
	int debitCount = 0;
	int creditCount = 0;

	void debitAmt(int amt)
	{
		balance = balance - amt;
		debitCount ++;
	}
	void creditAmt(int amt)
	{
		balance = balance + amt;
		creditCount ++;
	}
	void PrintInfo()
	{
		System.out.println("now Your Current balance is " + balance);
		System.out.println("Total Debit Oprations Done" + debitCount);
		System.out.println("Total Credit Oprations Done" + creditCount);
	}
	public static void main(String[] args)
	{
		BankDetail bankdetail = new BankDetail();
		bankdetail.creditAmt(100);
		bankdetail.creditAmt(200);
		bankdetail.debitAmt(300);
		bankdetail.creditAmt(8000);
		bankdetail.debitAmt(3000);	
		bankdetail.PrintInfo();
	}
	
}

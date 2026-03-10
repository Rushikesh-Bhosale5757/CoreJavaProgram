package SimpleProgram;

public class ArmstrongNumber 
{
   public static void main(String[] args) 
{
	int num=153;
	int org=num;
	int rem=0;
	int res=0;
	
	while(num>0)
	{ 
		rem=num%10;
		res =res +(rem*rem*rem);
		num = num/10;
	}
	if(res==org)
	{
		System.out.println("It is Armstrong Number");
	}
	else
	{
		System.out.println("Does Not Armstrong Number");
	}
	
}
}

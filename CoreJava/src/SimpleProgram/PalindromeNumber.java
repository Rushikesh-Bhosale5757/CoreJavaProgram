package SimpleProgram;

public class PalindromeNumber 
{
  public static void main(String[] args)
{
	int num=1221;
	int org=num;
	int rev=0;
	
	while(num>0)
	{
		rev= rev*10 + num%10;
		num=num/10;
	}
	
	if(rev==org)
	{
		System.out.println("It is Palindrome Number");
	}
	else
	{
		System.out.println("Does Not Palindrome Number");
	}
	
}
}

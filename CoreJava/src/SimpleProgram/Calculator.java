package SimpleProgram;

import java.util.Scanner;

public class Calculator 
{
  public static void main(String[] args) 
{
	
	  Scanner sc=new Scanner(System.in);
	  
	  System.out.println("Welcome To My Calculator");
	  
	  System.out.println("---------------------------");
	  
	  System.out.println("1.press 1 for Addition");
	  System.out.println("2.press 2 for Substraction");
	  System.out.println("3.press 3 for Multiplication");
	  System.out.println("4.press 4 for Division");
	  System.out.println("5.press 5 for Modules");
	  
	  int choice=sc.nextInt();
	  
	  switch(choice)
	  {
	  case 1:
	  {
		 System.out.println("Enter First Number");
		 int no1=sc.nextInt();
		 
		 System.out.println("Enter Second Number");
		 int no2=sc.nextInt();
		 
		 int res=no1+no2;
		 
		 System.out.println("Result :" + res);
	  }
	  break;
	  case 2:
	  {
		  System.out.println("Enter First Number");
		  int no1=sc.nextInt();
		  
		  System.out.println("Enter Second Number");
		  int no2=sc.nextInt();
		  
		  int res=no1-no2;
		  
		  System.out.println("Result :" + res);
	  }
	  break;
	  case 3:
	  {
		  System.out.println("Enter First Number");
		  int no1=sc.nextInt();
		  
		  System.out.println("Enter Second Number");
		  int no2=sc.nextInt();
		  
		  int res=no1*no2;
		  
		  System.out.println("Result :" + res);
	  }
	  break;
	  case 4:
	  {
		  System.out.println("Enter First Number");
		  int no1=sc.nextInt();
		  
		  System.out.println("Enter Second Number");
		  int no2=sc.nextInt();
		  
		  int res=no1/no2;
		  
		  System.out.println("Result :" + res);
	  }
	  break;
	  case 5:
	  {
		  System.out.println("Enter First Number");
		  int no1=sc.nextInt();
		  
		  System.out.println("Enter Second Number");
		  int no2=sc.nextInt();
		  
		  int res=no1%no2;
		  
		  System.out.println("Result :" + res);
	  }
	  break;
	  
	  default :
	  {
		  System.out.println("You Are Press Wrong Credintials");
	  }
	  
	  }
}
}

package SimpleProgram;

import java.util.Scanner;

public class HotelChava
{
  public static void main(String[] args) 
{
	System.out.println("*****************Welcome To Chava Hotel***************");
	
	Scanner sc=new Scanner(System.in);
	
	System.out.println("1.Press 1 for Veg Dishes");
	System.out.println("2.Press 2 for Non-Veg Dishes");
	
	int ip=sc.nextInt();
	
	switch(ip)
	{
	case 1:
	{
		System.out.println("Full Vegitirain Dishes");
		
		System.out.println("1.Press 1 For Vadapav---------20rs");
		System.out.println("2.Press 2 For Samosa-----------30rs");
		System.out.println("3.Press 3 For Pohe-----------25rs");
		System.out.println("4.Press 4 For Idali----------50rs");
		
		int choice = sc.nextInt();
		
		switch(choice)
		{
		case 1:
		{
		   System.out.println("Enter No Of Dishes");
		   int no=sc.nextInt();
		   
		   System.out.println("Total Bill");
		   int result=no*20;
		   
		   System.out.println(result);
		  
		}
		break;
		case 2:
		{
			System.out.println("Enter No Of Dishes");
			int no=sc.nextInt();
			
			System.out.println("Total Bill");
			int result=no*30;
			
			System.out.println(result);
			
		}
		break;
		case 3:
		{
			System.out.println("Enter No Of Dishes");
			int no=sc.nextInt();
			
			System.out.println("Total Bill");
			int result=no*25;
			
			System.out.println(result);
		}
		break;
		case 4:
		{
			System.out.println("Enter No Of Dishes");
			int no=sc.nextInt();
			
			System.out.println("Total Bill");
			int result=no*50;
			
			System.out.println(result);
		}
		break;
		 
		default:
		{
			System.out.println("You Have Enter Wrong Credintial");
		}
		
		}
	}
	break;
	case 2:
	{
		System.out.println("Full Non-Veg Dishes");
		
		System.out.println("1.Press 1 For Chiken------200rs");
		System.out.println("2.Press 2 For Lolipop------100rs");
		System.out.println("3.Press 3 For Mutton------400rs");
		System.out.println("4.Press 4 For FishFry------250rs");
		
		int choice=sc.nextInt();
		
		switch(choice)
		{
		case 1:
		{
			System.out.println("Enter No Of Dishes");
			int no=sc.nextInt();
			
			System.out.println("Total Bill");
			int result=no*200;
			
			System.out.println(result);
		}
		break;
		case 2:
		{
			System.out.println("Enter No Of Dishes");
			int no=sc.nextInt();
			
			System.out.println("Total Bill");
			int result=no*100;
			
			System.out.println(result);
		}
		break;
		case 3:
		{
			System.out.println("Enter No Of Dishes");
			int no=sc.nextInt();
			
			System.out.println("Total Bill");
			int result=no*400;
			
			System.out.println(result);
			
		}
		break;
		case 4:
		{
			System.out.println("Enter No Of Dishes");
			int no=sc.nextInt();
			
			System.out.println("Total Bill");
			int result=no*250;
			
			System.out.println(result);
		}
		break;
		
		default:
		{
			System.out.println("You Have Enter Wrong Credintials");
		}
		
		}
	}
	
	}
}
}

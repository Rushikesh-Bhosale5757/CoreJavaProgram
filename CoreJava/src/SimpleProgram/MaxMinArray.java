package SimpleProgram;

public class MaxMinArray 
{
  public static void main(String[] args) 
{
	int arr[]= {12,23,45,67,20,38};
	int max=arr[0];
	int min=arr[0];
	
	for(int i=0;i<arr.length;i++)
	{
		if(arr[i]>max)
		{
			max=arr[i];
		}
		else if(arr[i]<min)
		{
			min=arr[i];
		}
		
	}
	System.out.println("max Of array"+ max + "Min Of Array"+ min);
}
}

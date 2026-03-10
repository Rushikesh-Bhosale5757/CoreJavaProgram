package SimpleProgram;

public class DuplicateArray 
{
   public static void main(String[] args) 
{
	int arr[]= {12,23,24,5,55,12,23};
	
	for(int i=0;i<arr.length;i++)
	{
		for(int j=i+1;j<arr.length;j++)
		{
			if(arr[i]==arr[j])
			{
				System.out.println(arr[j]);
			}
		}
	}
}
}

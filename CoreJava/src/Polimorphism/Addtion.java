package Polimorphism;

public class Addtion 
{
    
	public void Add(int a, int b)
	{
		System.out.println("Addition Of Numbers");
		int res=a+b;
		System.out.println(res);
	}
	
	public void Add(double a,int b)
	{
		System.out.println("Addition Of Numbers");
		double res=a+b;
		System.out.println(res);
	}
	
	public static void main(String[] args)
    {
		Addtion a=new Addtion();
		
		a.Add(10, 20);
		a.Add(20.00, 45);
				
	}
	
}

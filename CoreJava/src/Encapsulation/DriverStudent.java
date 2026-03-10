package Encapsulation;

public class DriverStudent 
{
  public static void main(String[] args) 
{
	Student s=new Student();
	
	s.setAge(12);
	s.setEducation("BCom");
	s.setLocation("Pune");
	s.setName("Rahul");
	
	System.out.println(s.getAge());
	System.out.println(s.getEducation());
	System.out.println(s.getLocation());
	System.out.println(s.getName());
	
	
}
}

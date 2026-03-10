package JdbcConnectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Student 
{
  public static void main(String[] args) throws Exception 
{
	  String name="Aviraj";
	  int age=22;
	  String sirname="Bhosale";
	  String city="Pune";
	  
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mongodb","root","Bhosale@5757");
	
	PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?,?)");
	
	ps.setString(1, name);
	ps.setInt(2, age);
	ps.setString(3, sirname);
	ps.setString(4, city);
	
	
	int stu = ps.executeUpdate();
	
	if(stu>0)
	{
		System.out.println("Student Are Inserted");
	}
	else
	{
		System.out.println("Student Are Not Insert");
	}
	
}
}

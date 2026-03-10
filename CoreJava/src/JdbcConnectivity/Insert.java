package JdbcConnectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Insert 
{
	
   public static void main(String[] args) throws Exception 
{
	String name = "Anna";
	int age = 24;
	String sirname = "Jadhav";
	String city = "Satara";

	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mongodb","root","Bhosale@5757");
	
	PreparedStatement ps=con.prepareStatement("insert into student(name, age, sirname,city) values(?,?,?,?)");
	
	
	ps.setString(1, name);
	ps.setInt(2, age);
	ps.setString(3, sirname);
	ps.setString(4, city);
	
	int i=ps.executeUpdate();
	
	if(i>0)
	{
		System.out.println("Student inserted Susscesfully");
	}
	else
	{
		System.out.println("Student are Not Insert");
	}
}
}

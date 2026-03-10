package JdbcConnectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Retrive 
{
   public static void main(String[] args) throws Exception
{
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mongodb","root","Bhosale@5757");
	PreparedStatement ps = con.prepareStatement(" select * from student");
	
	
	ResultSet rs = ps.executeQuery();
	
	while(rs.next())
	{
		String Name = rs.getString(1);
		int Age = rs.getInt(2);
		String Sirname = rs.getString(3);
		String City = rs.getString(4);
		
		
		System.out.println("Name:"+ Name);
		System.out.println("Age:"+ Age);
		System.out.println("Sirname:"+ Sirname);
		System.out.println("City:"+ City);
		
		System.out.println("-------------------------------");
	}
	
}
}

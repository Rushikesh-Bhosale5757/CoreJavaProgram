package JdbcConnectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Update 
{
   public static void main(String[] args) throws Exception
{
	 String name="Soham";
	 int age=22;
	   
	Class.forName("com.mysql.cj.jdbc.Driver");
	
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mongodb","root","Bhosale@5757");
	PreparedStatement ps = con.prepareStatement("update student set name=? where age=?");
	
	ps.setString(1, name);
	ps.setInt(2, age);
	
	int update = ps.executeUpdate();
	
	if(update>0)
	{
		System.out.println("Update Succesful");
	}
	else
	{
		System.out.println("Not Update ");
	}
}
}

package SingleInheritance;

public class Mobile 
{
  private String mobName;
  private String mobColor;
  private double mobPrice;
  private String mobCompany;
  
  public Mobile()
  {
	  
  }
  
  public Mobile(String mobName,String mobColor,double mobPrice,String mobCompany)
  {
	  this.mobName=mobName;
	  this.mobColor=mobColor;
	  this.mobPrice=mobPrice;
	  this.mobCompany=mobCompany;
  }
  
  public void displayMobile()
  {
	  System.out.println("Mobile Name"+ mobName);
	  System.out.println("Mobile Color"+ mobColor);
	  System.out.println("Mobile Price"+ mobPrice);
	  System.out.println("Mobile Comapny"+ mobCompany);
  }
  
}

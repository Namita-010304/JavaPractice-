package class_practice;

public class Employ {
	private int id ;
	private String name;
	private double salary;
	public void setName(String name)
	{
		this.name = name ;
	}
	public void setid(int id){ 
		this.id = id;
	}
	public void setSalary(Double salary){
		this.salary = salary; 
	}
	public String getName(){  
		return name; 
	}
	public int getid(){ 
		return id;
	}
	public String getSalary(){
		return String.format("%.2f", salary );
	} 
	public static void main(String [] args)
	{
		Employ e  = new Employ();
		e.setName("EMp1");
		e.setid(101);
		e.setSalary(2000.0);
		System.out.println(e.getName());
		System.out.println(e.getid());
		System.out.println(e.getSalary()); 

		
	}
}

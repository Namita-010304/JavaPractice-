package class_practice;
class Person1
{
	private String name;
	private int age;
	private String country;
	
	public void setName(String name)
	{
		this.name = name ;
	}
	public void setAge(int age){ 
		this.age = age;
	}
	public void setCountry(String country){
		this.country = country; 
	}
	public String getName(){ 
		return name;
	}
	public int getAge(){ 
		return age;
	}
	public String getCountry(){
		return country;
	}
	
}
public class Person 
{
	
	public static void main(String [] args) 
	{
		Person1 p1 = new Person1();
		p1.setAge(10);
		p1.setCountry("India");
		p1.setName("Bala");
		System.out.println(p1.getName()); 
		System.out.println(p1.getAge());
		System.out.println(p1.getCountry());

	} 
}


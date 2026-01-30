package class_practice;
class Addres1
{
	String state;
	String city;
	
	Addres1(String city, String state)
	{
		this.city =city;
		this.state= state;
	}
	 public void display()
	 {
		 System.out.println("City is " + city + " State is " + state);
	 }
}
class Studentt
{
	int id;
	String name;
	double marks;
	Addres1 address;
	public Studentt(int id , String name, double marks, Addres1 address)
	{
		this.id=id;
		this.name=name;
		this.marks=marks;
		this.address=address;
	}
	public void display() 
	{
		System.out.println("Id is " + id);
		System.out.println("NAme is " + name);
		System.out.println("Marks is " + marks);
		address.display();
		//this.add.display_add();
	}

}
public class Student {
	public static void main(String [] args)
	{
		Addres1 ad = new Addres1("jal","pujn");
		ad.display();
		
		Studentt st = new Studentt(1,"harsgit",83.1,ad); 
		st.display();
	}
}

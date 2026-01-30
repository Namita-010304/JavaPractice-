package class_practice;

public class Laptop 
{
	String brand;
	int ramSize;
	double price;
	
	Laptop()
	{
		this.brand = "Unknown";
		this.ramSize= 8;
		this.price = 50000;
	}

	Laptop(String brand)
	{
		this();
		this.brand = brand;
	}
	Laptop(String brand , int ramSize)
	{
		this(brand);
		this.brand = brand;
		this.ramSize = ramSize;
	}
	Laptop(String brand , int ramSize, double price)
	{
		this(brand, ramSize);  
		this.price = price; 
	}
	
	public void printDetails()
	{				//if u want to make it static, pass on aobj laptop l use l.brand, l.price etc
					//call in main using 
					//Laptop.printdetails(l1);
		System.out.println("Laptop brand is "+ brand);
		System.out.println("Laptop price is "+ price);
		System.out.println("Laptop ram size is "+ ramSize);

	}
	public static void main(String []args)
	{
		Laptop l1 = new Laptop();
		l1.printDetails();
		Laptop l2 = new Laptop("Acer");
		l2.printDetails();
		Laptop l3 = new Laptop("Lenovo",10); 
		l3.printDetails();
		Laptop l4 = new Laptop("Macbook",12,120000);
		l4.printDetails();
		
	}
}

package class_practice;


class Address{
	String city;
	Address(String city)
	{
		this.city = city;
	}
}

class Employee 
{
	int id ;
	Address address;
	
	Employee(int id , Address address)
	{
		this.id = id ;
		this.address = address;
	}
	Employee(Employee obj)
	{ 
		this.id = obj.id ;
		this.address = obj.address; 
	}
	
}


public class ShallowCopyDemo
{
	public static void main(String[]args)
	{
		Address addr = new Address("Delhi");
		Employee emp1 =  new Employee(1,addr);
		Employee emp2 =  new Employee(emp1); 
		emp2.address.city="Jalandhar"; 
		System.out.println("Employee 1 city : "+ emp1.address.city);
		System.out.println("Employee 2 city : "+ emp2.address.city); 

	} 
}

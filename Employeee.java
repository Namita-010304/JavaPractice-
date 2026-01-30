package class_practice;

public class Employeee 
{
	
		int id ;
		String name ;
		double salary;
		Employeee()
		{
			this.id = 00;
			this.name="Unknown" ; 
			this.salary =1000;
		}
		Employeee(int id, String name, double salary)
		{
			this();
			this.id = id;
			this.name = name ; 
			this.salary =salary;
		}
		public void printdetails()
		{
			System.out.println("id is "+ id);
			System.out.println("name is "+ name);
			System.out.println("Salary is "+ salary);
		}
		public static void main(String[]args)
		{
			Employeee e1 = new Employeee(101,"Namita",10000);
			e1.printdetails();
			Employeee e2 = new Employeee(102,"Shan",2000);
			e2.printdetails();
			Employeee e3 = new Employeee(103,"karan",12000);
			e3.printdetails();
			Employeee e4 = new Employeee(104,"Berta",34000);
			e4.printdetails();


		}
	}



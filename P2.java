package class_practice;

public class P2 {
	int id ;
	String name;
	int marks[];
	
	P2(int id , int[]marks, String name)
	{
		this.id=id;
		this.name= name;
		this.marks=marks;
	}
	P2(P2 obj) 
	{
		this.id = obj.id;
		this.name = obj.name;
		this.marks = new int[obj.marks.length];
		for(int i =0;i<obj.marks.length;i++)
		{
			this.marks[i]=obj.marks[i];
		}
	}
	
	public static void main(String[] args)
	{
		P2 Student = new P2(1,new int [] {7,8,5},"Rohit" );
		P2 Student2 = new P2(Student);
		Student2.marks[0]=9;
		System.out.println("Student 1 ");
		System.out.println("Student 1 id "+ Student.id);
		System.out.println("Student 1 name "+ Student.name);
		System.out.println("Student 1 marks "+ Student.marks[0] + " ," + Student.marks[1] + "," + Student.marks[2]);
		
		System.out.println("Student 2 ");
		System.out.println("Student 2 id "+ Student2.id);
		System.out.println("Student 2 name "+ Student2.name);
		System.out.println("Student 1 marks "+ Student2.marks[0] + " ," + Student2.marks[1] + "," + Student2.marks[2]);
		
	}
}

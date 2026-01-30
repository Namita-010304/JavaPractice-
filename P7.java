package class_practice;

public class P7 {
	int id ;
	String name;
	public P7(int id , String name)
	{
		this.id=id;
		this.name=name;
	}
	@Override 
	public boolean equals(Object obj) //boj pe pele se ref 2 pda hua h  
	{ 
		P7 ref =( P7) obj;
		return ref.id == this.id && ref.name == this.name;
	}
	public static void main(String [] args)
	{
		P7 ref = new P7(1,"modit");
		P7 ref2 = new P7(1,"modit");
		 
		System.out.println(ref==ref2);
		System.out.println(ref.equals(ref2));  //true if overriden 

		System.out.println(ref.hashCode()); //unique int dega jisse hmara address bnta h 
		System.out.println(Integer.toHexString(ref.hashCode())); //hex representation 
		System.out.println(ref); //obj address
		
		System.out.println(ref.getClass()); //class dega            --- claas p7 
		System.out.println(ref.getClass().getName()); //clas ka nam        --p7
	
		System.out.println( ref.getClass().getName() + "@" + Integer.toHexString(ref.hashCode()));
		
	}
}

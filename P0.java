package class_practice;

public class P0 {
	String brand;
	int storage;
	boolean is5g;
	
	P0()
	{
		this.brand = "unknown";
		this.storage  = 64;
		boolean is5g = false;
	}

	P0(int storage)
	{
		this();		
		this.storage = storage;
	}

	P0(String brand)
	{
		this();
		this.brand = brand;
	}
	P0(boolean is5g)
	{
		this();
		this.is5g = is5g;
	}
	P0(int storage,boolean is5g)
	{
		this();
		
		this.storage = storage;
		this.is5g = is5g;
	}
	
	P0(String brand,int storage,boolean is5g)
	{
		this.brand = brand;
		this.storage = storage;
		this.is5g = is5g;
	}
	public static void main(String [] args)
	{
		P0 x = new P0("samsung",2,true);
		System.out.println("brand name "+x.brand + "  Storage " + x.storage + "  is5g? " + x.is5g);
		P0 x12 = new P0(2,false);
		System.out.println("brand name "+x12.brand + "  Storage " + x12.storage + "  is5g? " + x12.is5g);
	}
}

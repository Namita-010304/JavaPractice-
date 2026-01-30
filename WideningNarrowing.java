package class_practice;

public class WideningNarrowing {
	public static void main(String [] args)
	{
		double a = 45.78;
		int b = (int)a;
		System.out.println("Double was: " + a + " int is: " +b);
		int c = 130;
		int d = (byte)c;
		System.out.println("int was: " + c + " byte is: " + d);
		long c1 = 987654321;
		int d1 = (int)c1;
		short e = (short)d1; 
		byte f = (byte) e; 
		
		System.out.println("long was: " + c1 + " int is: " + d1 + " short is: "+ e + " byte is: " + f);

	}
}

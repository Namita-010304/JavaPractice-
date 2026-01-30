package class_practice;
interface Resizabl
{
	public int resizeWidth(int width);
	public int resizeHeight(int height);

}
class Rectangl implements Resizabl
{
	private int width; 
	private int height;
	
	Rectangl(int width , int height) 
	{
		this.width=width; 
		this.height=height;
	}
	public int getW()
	{
		return width;
	}
	public int getH() 
	{
		return height;  
	}
	@Override 
	public int resizeWidth(int width)
	{ 
		this.width=width;
		return this.width;
	}
	public int resizeHeight(int height)
	{ 
		this.height=height; 
		return this.height;
	}
	public String toPrint() 
	{
	        return "Width = " + width + ", Height = " + height; 
	} 
}
public class InterFacesProg {
	public static void main(String [] args)
	{
		Rectangl rt = new Rectangl(10,5);
		//init recttangle
		System.out.println(rt.toPrint());
		
		rt.resizeHeight(23);
		rt.resizeWidth(12);
		
		System.out.println(rt.toPrint());
		
	}
}

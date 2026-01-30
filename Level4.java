package class_practice;

//upcast downcast  
class Level1
{
	int a =10;
}
class Level2 extends Level1
{
	int b = 20;
}
class Level3 extends Level2
{
	int c = 30;
}
 class Level5 extends Level3
{
	int d = 40;
}
public class Level4
{
	public static void main(String[] args)
	{
		Level1 ref1 = new Level5(); 
		Level2 ref2 = (Level2)ref1;
		Level3 ref3 = (Level3)ref2;
		Level5 ref4 = (Level5)ref3;
		
		
		
	}

}

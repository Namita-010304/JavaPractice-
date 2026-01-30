package class_practice;
enum OrderStatus{
	PLACED(1,"xyz"),PREPARING(2,"ABC"),OUT_FOR_DELIVERY(3,"efh"),DELIVERED(4,"lmn"),CANCELLED(5,"lpu");
	private int code;
	private String message;
	private OrderStatus(int code,String message) {
		this.code = code;
		this.message = message;
	}
	public int getCode() {
		return code; 
	}
	public String getMessage() {
		return message;
	}	
}
class Orderr {
	int orderId;
	OrderStatus status;
	public Orderr(int orderId, OrderStatus status) {
		this.orderId = orderId;
		this.status = status;
	}
}
public class P10 {
	public static void main(String[] args) {
		Orderr o1 = new Orderr(101, OrderStatus.CANCELLED);
		Orderr o2 = new Orderr(102, OrderStatus.OUT_FOR_DELIVERY);
		Orderr o3 = new Orderr(103, OrderStatus.PLACED);
		printOrder(o1);
		printOrder(o2);
		printOrder(o3);
		
	}
	static void printOrder(Orderr order) {
        System.out.println("OrderId : " + order.orderId + " | Status : " + order.status.name() + " | Code : " + order.status.getCode() + " | Message : " + order.status.getMessage() );
    }
}





//import java.util.Scanner;
//
//enum Student_Names {
//	Aditya,Devansh,Vishnu,Animesh,Mohit,Pawan,Nitish,Kabir;
//}
//public class P9 {
//	public static void main(String[] args) 
//{
//		System.out.println("main start");
//		Scanner sc = new Scanner(System.in);
//		System.out.print("enter value: ");
//		String find = sc.next();



//		Student_Names f = Student_Names.valueOf(find);



//		Student_Names[] names = Student_Names.values();


//		for(Student_Names name : names) 
//{
//			if (f==name)  
//			{
//				System.out.println(find+" is present" + name.ordinal());
//			}
//		}
//		
//		System.out.println("main end");
//	}
//}
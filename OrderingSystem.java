package class_practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
class OrderComparator implements Comparator<Order> 
{
	@Override
	public int compare(Order o1, Order o2)  
	{
		int cmp = Double.compare(o1.orderAmount,o2.orderAmount);
		if(cmp!=0) return cmp;
		cmp=Integer.compare(o1.itemCount,o2.itemCount); 
		if(cmp!=0) return cmp; 
		cmp=Long.compare(o1.orderTime,o2.orderTime);
		if(cmp!=0) return cmp; 
		cmp=o1.customerName.compareTo(o2.customerName);  
		if(cmp!=0) return cmp; 
        return Integer.compare(o1.orderId, o2.orderId);

		
	}
}
class Order 
{
    int orderId;
    String customerName;
    double orderAmount;
    int itemCount;
    long orderTime;

    Order(int orderId, String customerName, double orderAmount,int itemCount, long orderTime) 
    {
        this.orderId = orderId;
        this.customerName = customerName;
        this.orderAmount = orderAmount;
        this.itemCount = itemCount;
        this.orderTime = orderTime;
    }

    @Override
    public String toString() 
    {
        return "OrderId: " + orderId + ", Customer: " + customerName + 
               ", Amount: " + orderAmount +
               ", Items: " + itemCount +
               ", Time: " + orderTime;
    }
}
 
public class OrderingSystem 
{
	public static void main(String[] args) 
	{

        List<Order> orders = new ArrayList<>();

        orders.add(new Order(101, "Alice", 2500.0, 5, 1700000000000L));
        orders.add(new Order(102, "Bob", 2500.0, 3, 1700000000000L));
        orders.add(new Order(103, "Charlie", 1800.0, 4, 1699990000000L));
        orders.add(new Order(104, "Alice", 2500.0, 3, 1699980000000L));
        orders.add(new Order(105, "Bob", 2500.0, 3, 1699980000000L));
        
        
        System.out.println("Before Sorting:");
        for (Order o : orders) {
            System.out.println(o);
        }

        // Sorting using Comparator
        Collections.sort(orders, new OrderComparator());
        System.out.println("\nAfter Sorting:");
        for (Order o : orders) 
        {
            System.out.println(o);
        }
    }
	
}



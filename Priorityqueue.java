package class_practice;

import java.util.PriorityQueue;

class Task implements Comparable<Task>
{
	String name;
	int priority;
	public Task(int priority , String name)
	{
		this.name= name;
		this.priority= priority;
	}
	@Override
	public int comapreTo(Task other)
	{
		return this.priority-other.priority;
	}
	@Override
	public String toString()
	{
		return "[Task Name: " + name +"Priority: " + priority + "]";
	}
}
public class Priorityqueue {
	public static void main(String[] args)
	{ 
		 PriorityQueue<Task> pq = new PriorityQueue<>();
		 pq.add(new Task(1,"Email"));
		 pq.add(new Task(3,"copy"));
		 pq.add(new Task(4,"Paste"));
		 pq.add(new Task(5,"qwerty"));
		 pq.add(new Task(2,"xyz"));
		 while(!pq.isEmpty())
		 {
			 Task task  = pq.poll();
			 System.out.println(task);
		 }
		 System.out.print(pq.peek());
		 
	}
}

package collectionFramework.queue.priorityQueue;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo1 {

	public static void main(String[] args) {
		Queue<Integer> p1 = new PriorityQueue<Integer>();
		
		p1.add(90);
		p1.add(23);
		p1.add(10);
		p1.add(45);
		p1.add(56);
		p1.add(2);
		
		System.out.println(p1);
		
		System.out.println(p1.peek());//Retrieves head element (the one with highest priority / smallest value) without removing it.
		System.out.println(p1.poll());//Retrieves and removes the head of the queue.
		System.out.println(p1);
		
		p1.remove();//remove the specific element
		System.out.println(p1);
		
		
		Queue<Integer> p2 = new LinkedList<Integer>();
		p2.add(90);
		p2.add(23);
		p2.add(10);
		p2.add(45);
		p2.add(56);
		p2.add(2);
		
		System.out.println(p2);
		
		System.out.println(p2.peek());//Retrieves head element (the one with highest priority / smallest value) without removing it.
		System.out.println(p2.poll());//Retrieves and removes the head of the queue.
		System.out.println(p2);
		
		p2.remove(56);//remove the specific element
		System.out.println(p2);

	}

}

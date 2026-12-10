package Collection;

import java.util.*;

public class QueuePractic {
	
	public static Queue<Integer>  Traversing(Queue<Integer> obj) {
		for(int i=0;i<obj.size();i++) {
			System.out.print(obj.peek()+",");
			obj.add(obj.remove());
			
		}
		return obj;
	}
	
	public static void main(String[] args) {
		Queue<Integer> q=new LinkedList<>();
		q.add(23);
		q.add(78);
		q.add(67);
		System.out.println();
		
		
	//	System.out.println(QueuePractic.Traversing(q));
	}

}

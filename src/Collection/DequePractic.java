package Collection;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;

public class DequePractic {
	public static void DequeIteration(Deque<Integer> x) {
		Iterator<Integer> itr= x.iterator();
        while(itr.hasNext()){
            System.out.print(itr.next()+" ");
        }
        System.out.println();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Queue<Integer> q=new PriorityQueue<>();
		Deque<Integer> dq=new ArrayDeque<>();
		dq.add(23);dq.add(78);
		dq.addFirst(90);dq.addLast(90);
		DequePractic.DequeIteration(dq);
		
		q.add(2);dq.add(2);
		q.offer(5);dq.offer(5);
	//	q.clear();
		dq.clear();
		System.out.println(dq.peekFirst());
		System.out.println(q);
		System.out.println(dq);


	}

}

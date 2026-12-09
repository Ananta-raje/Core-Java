package com.collectionInterface;

import java.util.*;

public class Demo {
	public static void main(String[] args) {
		Collection<Integer> c = new ArrayList<>();

		c.add(1);
		c.add(2);
		c.add(3);

//		//size()
//		int n = c.size();
//		
//		System.out.println(c.size());
//		
//		//isEmpty()
//		System.out.println(c.isEmpty());
//		
//		//contains(Object o)
//		System.out.println(c.contains(2));
//		
//		//iterate() --> Iterator
//		Iterator<Integer> i= c.iterator();
//		
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}

		// Object[] toArray();

//		Object[] obj= c.toArray();
//		
//		for(Object o: obj) {
//			System.out.println(o);
//		}

		// T[] toArray(T[] a)

//		Integer[] arr = c.toArray(new Integer[0]);
//		
//		for(Integer i : arr) {
//			System.out.println(i);
//		}

		// boolean add(E e)
//		boolean b = c.add(4);
//
//		System.out.println(b);// true
//
//		boolean b1 = c.add(1);
//		System.out.println(1);// false in case of HashSet

		// boolean remove(Object obj)

//		System.out.println(c.remove(3));
//
//		for (Integer i : c) {
//			System.out.println(i);
//		}
		
		
		//addAll(Colleaction <? extends E> c)
//		c.addAll(List.of(5,6,7,8,9));
//		
//		System.out.println(c);
		
		
		//boolean containsAll(Colleaction<?> c)
		
		//System.out.println(c.containsAll(List.of(1,2,3)));
		
		//boolean removeAll(Colleaction<?> c)
//		c.removeAll(List.of(1,2));
//		System.out.println(c);
		
		//boolean reatinAll(Colleaction<?> c);---> Intersection
//		c.retainAll(List.of(1,2));
//		System.out.println(c);
		
		//clear()
		
		c.clear();
		System.out.println(c);
		
	
		
		
		

	}
}

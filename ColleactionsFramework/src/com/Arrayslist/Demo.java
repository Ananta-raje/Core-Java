package com.Arrayslist;

import java.util.ArrayList;

public class Demo {
	public static void main(String[] args) {
//		ArrayList<Integer> list = new ArrayList<Integer>();
//		
//		//Add an element O(1)
//		 list.add(1);
//         list.add(2);
//         list.add(3);
//         list.add(4);
//         list.add(5);
//         System.out.println(list);
//         
//         //add an element at index O(n)
//          list.add(2, 9);
//          System.out.println(list);
//          
//          //get element O(1)
//        int element =   list.get(3);
//        System.out.println(element);
//        
//        //Remove or delete an element O(n)
//        list.remove(2);
//        System.out.println(list);
//
////      set element O(n)  replace original number with new number not add
//        list.set(2 , 7);
//        System.out.println(list);
//        
//      //contains   true  or false 
//        System.out.println(list.contains(11));
//        System.out.println(list.contains(1));
//        
//      //size
//		System.out.println(list.size());
//		
//	 //reversed
//		System.out.println(list.reversed());
//		
//		//print the arrayList
//         for(int i = 0 ; i < list.size(); i++){       //loop method → फक्त print करते, original list बदलत नाही.
//             System.out.print(list.get(i) + " ");
//         }
//         System.out.println();
//      
//       //print the reverse of an arrayList O(n)- linear time complexity
//             for(int i = list.size() - 1 ; i >= 0; i-- ){     //loop method → फक्त reverse order मध्ये print करते, original list बदलत नाही.
//                     System.out.print(list.get(i) + " ");
//             } 
//             System.out.println();
//             
//       //Maximum from an ArrayList
//             int max = Integer.MIN_VALUE;
//             
//             for(int  i = 0; i < list.size(); i++) {
//            	 if (list.get(i) > max) {
//					max = list.get(i);
//				}
//             }
//             
//             System.out.println(max);
//             
             
       
             
             ArrayList list = new ArrayList();
             
             list.add(10);
            list.add(20);
            
            
            System.out.println(list);
            
            
			list.add("Hello");
			list.add(89.99);
			list.add('c');
			list.add(true);
            
            System.out.println(list);
             
             

	}
}

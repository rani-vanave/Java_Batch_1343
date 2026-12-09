package com.collection;

import java.util.ArrayList;

public class Program_UpdateElement {
	public static void main(String[] args) {
		ArrayList<Integer> list=new ArrayList<Integer>();
		list.add(46);
		list.add(32);
		list.add(23);
		System.out.println("Original List :" + list);
		
		list.add(40);
		System.out.println("After Adding : " + list);
		list.set(1,25);
		System.out.println("After Updating :"+ list);
		list.remove(2);
		System.out.println("After Removing : "+ list);
		
}

}

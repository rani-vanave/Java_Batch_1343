package com.collection;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class RemoveDuplicate {
	public static void main(String[] args) {
		ArrayList<Integer> list =new ArrayList<Integer>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(20);
		list.add(10);
		
		LinkedHashSet<Integer> set= new LinkedHashSet<Integer>(list);
		
		ArrayList<Integer> newlist=new ArrayList<Integer>(set);
		
		System.out.println("After Removing Duplicates : " + newlist);
		
		
	}

}

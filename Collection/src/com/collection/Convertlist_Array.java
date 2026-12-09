package com.collection;

import java.util.ArrayList;

public class Convertlist_Array {
	public static void main(String[] args) {
		ArrayList<Integer>list =new ArrayList<Integer>();
		
		list.add(20);
		list.add(32);
		list.add(34);
		list.add(41);
		list.add(74);
		
		Integer arr[]=list.toArray(new Integer [0]);
		System.out.println("Array Elements : ");
		for (int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		
	}

}

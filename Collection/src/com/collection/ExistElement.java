package com.collection;

import java.util.ArrayList;

public class ExistElement {
	public static void main(String[] args) {
		ArrayList<Integer> list=new ArrayList<Integer>();
		
		list.add(5);
		list.add(37);
		list.add(92);
		list.add(35);
		
		int num=35;
		if(list.contains(num)) {
			System.out.println("Element Found  " );
		}else {
			System.out.println("Element Not Found");
		}
	}

}

package com.collection;

import java.util.ArrayList;
import java.util.Collections;

public class ReverseList {
	public static void main(String[] args) {
		ArrayList<Integer>list =new ArrayList<Integer>();
		list.add(10);
		list.add(30);
		list.add(56);
		list.add(40);
		Collections.reverse(list);
		
		System.out.println("Reverse List : " + list);
	}

}

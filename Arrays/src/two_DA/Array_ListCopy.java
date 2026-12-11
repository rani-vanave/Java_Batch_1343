package two_DA;

import java.util.ArrayList;

public class Array_ListCopy {
	public static void main(String[] args) {
		ArrayList<Integer>list1=new ArrayList<Integer>();
		list1.add(30);
		list1.add(20);
		list1.add(10);
		list1.add(40);
		ArrayList<Integer>list2= new ArrayList<Integer>(list1);
		System.out.println("First List : " + list1);
		System.out.println("Second List : " + list2);
	}
}

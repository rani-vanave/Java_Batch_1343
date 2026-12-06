package com.array;

public class Array_Remove {
	public static void main(String[] args) {
			int arr[]= {20,15,10,5,10,15,20};
			for(int i=0;i<arr.length;i++) {
				boolean duplicate=false;
				for(int j=0;j<i;j++) {
					if(arr[i]==arr[j]) {
						duplicate=true;
						break;
					}
				}
				if(!duplicate) {
					System.out.println("duplicate element : " +arr[i]);
				}
			}
		}
		
		
	}



package com.array;

public class Array_Palindrome {
public static void main(String[] args) {
	
       int a[] = {10, 20, 30, 20, 10};

        boolean palindrome = true;

        for(int i = 0; i < a.length / 2; i++) {

            if(a[i] != a[a.length - 1 - i]) {
                palindrome = false;
                break;
            }
        }

        if(palindrome) {
            System.out.println("Array is Palindrome");
        } else {
            System.out.println("Array is Not Palindrome");
        }
    }
}
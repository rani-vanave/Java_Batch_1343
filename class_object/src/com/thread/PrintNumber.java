package com.thread;

public class PrintNumber extends Thread {
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println(i);
		}
	}
	public static void main(String[] args) {
		PrintNumber p= new PrintNumber();
				p.start();
	}

}

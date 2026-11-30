package com.thread;

public class Using_Join  extends Thread{
	public void run() {
		for(int i=1;i<=15;i++) {
			System.out.println(i);
		}
		
	}
	public static void main(String[] args) {
		Using_Join u=new Using_Join();
		u.start();
		try {
			u.join();
		}catch(InterruptedException e) {
			System.out.println(e);
		}
		System.out.println("Main thread complete");
	}

}

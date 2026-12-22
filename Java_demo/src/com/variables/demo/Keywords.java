package com.variables.demo;

public class Keywords {
	static int a=10;// declare static keyword outside the method with (static)keyword
//		int a=20; we wont reassign the static value
		int b=20;
	static void display() {
		System.out.println(a);
	}
	void diaplay() {
		System.out.println(b);
	}
	public static void main(String[] args) {
		
		Keywords k=new Keywords();
	System.out.println(k.a);
	k.display();
	k.display();
	
	}

}

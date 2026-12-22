package com.polymorphism.demo;

public class Methodoverloading {
	
	int add(int a,int b) {
		return a+b;
	}
	int add(int a,int b,int c) {
		return a+b+c;
	}

	public static void main(String[] args) {
		
		Methodoverloading m=new Methodoverloading();
		
		System.out.println(m.add(22, 18));
		System.out.println(m.add(24, 56, 11));
		System.out.println(m.add(43, 45));
	}

}

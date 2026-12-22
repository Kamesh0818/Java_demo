package com.polymorphism.demo;

public class Methodoverriding {
	
	void human() {
		System.out.println("Going to Office");
	}
public static void main(String[] args) {
		
		Methodoverriding m=new method();
		
		m.human();
	}
}
class method extends Methodoverriding {
	void human() {
		System.out.println("Going to Home");
	}
}


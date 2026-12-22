package com.encapsulation.demo;

public class encapsulation {
	
	private int num;
	private String mail;
	private String Location;
	
	public int getnum() {
		return num;
	}
	public void setnum(int num) {
		this.num=num;
	}
	public String getmail() {
		return mail;
	}
	public void setmail(String mail) {
		this.mail=mail;
	}
	public String getLocation() {
		return Location;
	}
	public void setLocation(String Location) {
		this.Location=Location;
	}
	public static void main(String[] args) {
		encapsulation e=new encapsulation();
		
		e.setnum(621457891);
		e.setmail("kameshreddy2k2@gmail.com");
		e.setLocation("Bangalore");
		
		System.out.println(e.getnum());
		System.out.println(e.getmail());
		System.out.println(e.getLocation());
		System.out.println(e.getClass());// printing class
		System.out.println(e.getmail());
	}

}

package com.cg;

public class StaticDemo {
	
	static String name="rahul";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hello, this is my main method");
		StaticDemo.myStaticMethod();
		System.out.println(StaticDemo.name);
		StaticDemo.demo();
	}
	
	static {
		System.out.println("Static block");
	}
	
	static void myStaticMethod() {
		System.out.println("Inside method-1");
	}
	
	static void demo() {
		int marks =99;
		System.out.println(marks);
	}

}

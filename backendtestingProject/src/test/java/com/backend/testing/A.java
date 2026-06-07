package com.backend.testing;

public class A {

	public static A a()
	{
		System.out.println("excute mtd a");
		return new A();
	}
	public static A b()
	{
		System.out.println("excute mtd b");
		return new A();
	}
	public static B c()
	{
		System.out.println("excute mtd c");
		return new B();
	}
}

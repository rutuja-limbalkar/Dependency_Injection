package com.rutuja;

public class Cash implements Payment{

	@Override
	public void pay(int amt) {
		System.out.println("The Bill amt:"+amt+"paid throug cash");
	}
}

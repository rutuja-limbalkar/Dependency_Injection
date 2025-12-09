package com.rutuja;

public class CreditCard implements Payment{

	@Override
	public void pay(int amt) {
		System.out.println("The Bill amt: "+amt+" paid through Credit card");
	}
}

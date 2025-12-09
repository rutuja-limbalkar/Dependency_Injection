package com.rutuja;

public class Customer {

	public static void main(String[] args) {
		Cash c=new Cash();
		DebitCard dc=new DebitCard();
		CreditCard cc=new CreditCard();
		
		Shopping s=new Shopping();//constructor injection
//		s.p=c;//field injection
		s.setPayment(cc);//setter injecion
		s.doPayment(300);
	}
}

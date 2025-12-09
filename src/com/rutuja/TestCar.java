package com.rutuja;

public class TestCar {
	public static void main(String args[]) {
PetrolEngine pe=new PetrolEngine();//dependent object
DieselEngine de=new DieselEngine();
//Car c=new Car();//target object
//c.e=de;//Field Injection;
//c.setEngine(de);//setter Injection
Car c=new Car(pe);//constructor Injection
c.drive();
}
}
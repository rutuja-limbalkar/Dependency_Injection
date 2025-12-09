package com.rutuja;

public class Car {

	Engine e;//capable of holding both diesel and petrol engine
	
	public Car(Engine e) {//constructor injection
		this.e=e;
	}
	void setEngine(Engine e) {//setter method
		this.e=e;
	}
	
	void drive() {
		if(e!=null) {
			e.start();
		}else {
			System.out.println("No Engine present inside the car");
		}
	}
}

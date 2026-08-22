package com.D21_08_2026.Praticse;

public class CarAutoShowroom  {
	String carModelName;
	public String getCarModelName() {
		return carModelName;
	}

	int fuelCapacity;
	String typeOfEngine;
	String brand;
	public void display() {
		System.out.println("carModelName : "+carModelName+" ,"+"fuelCapacity :"+fuelCapacity+" ,"+"typeOfEngine :"+typeOfEngine);
	}
	public int hashCode() {
		return this.carModelName.hashCode();
	}
	public boolean equals(Object obj) {
		CarAutoShowroom car = (CarAutoShowroom)obj;
		return this.carModelName.equals(car.carModelName);
	}
	
}

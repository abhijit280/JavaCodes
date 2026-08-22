package com.D21_08_2026.Praticse;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {
		Set<CarAutoShowroom> cars = new HashSet<>();

		cars.add(new Bmw("BMW X5", 60, "Petrol"));
		cars.add(new Bmw("BMW M4", 59, "Petrol"));

		cars.add(new Toyota("Toyota Fortuner", 80, "Diesel"));
		cars.add(new Toyota("Toyota Camry", 50, "Petrol"));

		cars.add(new Audi("Audi A6", 73, "Petrol"));
		cars.add(new Suzuki("Suzuki Swift", 37, "Petrol"));
		
		Iterator<CarAutoShowroom>itr = cars.iterator();
		while (itr.hasNext()) {
			CarAutoShowroom cardetails =  itr.next();
			cardetails.display();
			
		}

	}

}

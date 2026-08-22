package com.D21_08_2026.Praticse;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.Scanner;
public class Driver {
	static boolean result ;
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		
		Set<CarAutoShowroom> cars = new HashSet<>();

		cars.add(new Bmw("BMW", "BMW X5", 60, "Petrol"));
		cars.add(new Bmw("BMW", "BMW M4", 59, "Petrol"));
		cars.add(new Bmw("BMW", "BMW 3 Series", 59, "Petrol"));
		cars.add(new Bmw("BMW", "BMW X3", 60, "Diesel"));
		cars.add(new Bmw("BMW", "BMW i4", 84, "Electric"));

		cars.add(new Toyota("Toyota", "Toyota Fortuner", 80, "Diesel"));
		cars.add(new Toyota("Toyota", "Toyota Camry", 50, "Petrol"));
		cars.add(new Toyota("Toyota", "Toyota Innova Crysta", 55, "Diesel"));
		cars.add(new Toyota("Toyota", "Toyota Glanza", 37, "Petrol"));
		cars.add(new Toyota("Toyota", "Toyota Hyryder", 45, "Hybrid"));

		cars.add(new Audi("Audi", "Audi A6", 73, "Petrol"));
		cars.add(new Audi("Audi", "Audi A4", 54, "Petrol"));
		cars.add(new Audi("Audi", "Audi Q5", 70, "Petrol"));
		cars.add(new Audi("Audi", "Audi Q7", 85, "Diesel"));
		cars.add(new Audi("Audi", "Audi e-tron", 95, "Electric"));

		cars.add(new Suzuki("Suzuki", "Suzuki Swift", 37, "Petrol"));
		cars.add(new Suzuki("Suzuki", "Suzuki Baleno", 37, "Petrol"));
		cars.add(new Suzuki("Suzuki", "Suzuki Brezza", 48, "Petrol"));
		cars.add(new Suzuki("Suzuki", "Suzuki Grand Vitara", 45, "Hybrid"));
		cars.add(new Suzuki("Suzuki", "Suzuki Fronx", 37, "Petrol"));
		
		
		System.out.println("=========Welcome to the Showroom========");
		System.out.println("which type of car you want to see ");
		String car = sc.nextLine();
		
		Iterator<CarAutoShowroom>itr = cars.iterator();
		while (itr.hasNext()) {
			CarAutoShowroom cardetails =  itr.next();
			
			if (cardetails.brand.equalsIgnoreCase(car)) {
				cardetails.display();
				result = true;
			}
			//cardetails.display();
		}
		if (result == false ) {
			System.out.println(car+" : this brand cars are currently not avialable");
		}
		sc.close();

	}

}

package com.D21_08_2026.treeset;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

class cities implements Comparable<cities>{
	private String name;

	public cities(String name) {
		this.name = name;
	}
	public void display() {
		System.out.println("city : "+name);
	}
	@Override
	public int compareTo(cities o) {
		int result = this.name.compareTo(o.name);
		return result;
	}
	public int hashCode() {
		return this.name.hashCode();
	}
	public boolean equals(Object obj) {
		cities city = (cities)obj;
		return this.name.equals(city.name);
	}
	
}

public class Praticse {

	public static void main(String[] args) {

		Set<cities> city = new LinkedHashSet<cities>();
		city.add(new cities("bhubaneswar"));
		city.add(new cities("khrdha"));
		city.add(new cities("balugoan"));
		city.add(new cities("balugoan"));
		city.add(new cities("cuttuck"));
		city.add(new cities("rourkela"));
		city.add(new cities("berhmpur"));
		city.add(new cities("puri"));
		
		Set<cities> set = new TreeSet<cities>();
		Iterator<cities>itr = city.iterator();
		while (itr.hasNext()) {
			cities city1 =  itr.next();
			city1.display();
			set.add(city1);
			
			
		}
		System.out.println("=========================================\n==================sorted=================");
		Iterator<cities>itr1 =  set.iterator();
		while (itr1.hasNext()) {
			cities city2 = itr1.next();
			city2.display();
			
		}
	}

}

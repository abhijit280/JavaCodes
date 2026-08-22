package com.D21_08_2026.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) {

		Set<Ecom> ecoms = new HashSet<Ecom>();
		ecoms.add(new Ecom(100, "t-shirt", 250, true));
		ecoms.add(new Ecom(101, "Over sized t-shirt", 600, true));
		ecoms.add(new Ecom(101, "Pants", 1500, true));
		ecoms.add(new Ecom(102, "Shorts", 250, true));
		ecoms.add(new Ecom(105, "Shoes", 3000, true));
		ecoms.add(new Ecom(104, "handbag", 3000, true));
		
		
	
		Set<Ecom> set = new TreeSet<Ecom>();
		Iterator<Ecom> itr = ecoms.iterator();
		while (itr.hasNext()) {
			Ecom ecom = itr.next();
			// System.out.println(ecom);
			set.add(ecom);
		}
	// System.out.println(set);
		Iterator<Ecom> itr1 = set.iterator();
		while (itr1.hasNext()) {
			Ecom ecom1 = itr1.next();
			ecom1.display();
		}

}
}

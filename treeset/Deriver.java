package com.D21_08_2026.treeset;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

class Payment implements Comparable<Payment> {
	String payId;
	String name;

	public Payment(String payId, String name) {
		super();
		this.payId = payId;
		this.name = name;
	}

	@Override
	public int compareTo(Payment o) {
		int result = this.payId.compareTo(o.payId)/* this.name.compareTo(o.name) */;
		return result;
	}

	public String toString() {
		return payId + " = " + name;
	}
}

public class Deriver {

	public static void main(String[] args) {

		Set<Payment> paymentset = new TreeSet<Payment>();
		paymentset.add(new Payment("525255", "abhi"));
		paymentset.add(new Payment("852", "ashu"));
		paymentset.add(new Payment("85255", "dfghj"));
		paymentset.add(new Payment("855", "pradhan"));
		paymentset.add(new Payment("125412", "sahoo"));
		paymentset.add(new Payment("125412", "raju"));
		paymentset.add(new Payment("02585655", "deepak"));
		paymentset.add(new Payment("78852", "dipu"));
		System.out.println(paymentset);

		Iterator<Payment> itrPay = paymentset.iterator();
		while (itrPay.hasNext()) {
			Payment allpayments = itrPay.next();
			System.out.println(allpayments.name +" = "+allpayments.payId);
		}

	}

}

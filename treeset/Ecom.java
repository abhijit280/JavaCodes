package com.D21_08_2026.treeset;


	class Ecom implements Comparable<Ecom>{
		
		int productId;
		
		String productName;
		public int productPrice;
		boolean prdStatus;
		
		public Ecom(int productId, String productName, int productPrice, boolean prdStatus) {
			super();
			this.productId = productId;
			this.productName = productName;
			this.productPrice = productPrice;
			this.prdStatus = prdStatus;
		}
		public int hashCode() {
			
			return Integer.hashCode(this.productId);
		}
		public boolean equals(Object obj) {
			Ecom ecom = (Ecom) obj;
			return this.productId == ecom.productId;
		}
//		@Override
//		public String toString() {
//			return "Ecom [productId=" + productId + ", productName=" + productName + ", productPrice=" + productPrice
//					+ ", prdStatus=" + prdStatus + "]";
//		}
		@Override
		public int compareTo(Ecom o) {
			int result = Integer.compare(this.productPrice, o.productPrice);
			
			if (result == 0) {
				
				return Integer.compare(this.productId, o.productId);
				
			}
		    return result ;
		}
		public void display() {
		System.out.println("id : "+productId+" Name : "+productName+" Price : "+productPrice+" Status : "+prdStatus);
	}
		
	}


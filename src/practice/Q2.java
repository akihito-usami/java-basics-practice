package practice;

public class Q2 {

	public static void main(String[] args) {
		
		int subtotal = 31600;
		int rate;
		
		if (subtotal >= 30000) {
		    rate = 10;
		    
		} else if (subtotal >= 10000) {
		    rate = 5;
		    
		} else {
		    rate = 0;
		}
		int discount = (int) (subtotal * rate / 100);
		int total = subtotal - discount;
		
		System.out.println("小計:" + subtotal + "円");
		System.out.println("割引率:" + rate + "%");
		System.out.println("割引後:" + total + "円");
  }
}
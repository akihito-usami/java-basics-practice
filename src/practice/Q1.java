package practice;

public class Q1 {

	public static void main(String[] args) {
		
		int price = 880;
		int quantity = 3;
		int subtotal = price * quantity;
		int tax = (int) (subtotal * 0.1);
		int total = subtotal + tax;
		
		System.out.println("小計:" + subtotal + "円");
		System.out.println("消費税:" + tax + "円");
		System.out.println("合計:" +total +"円");

	}

}

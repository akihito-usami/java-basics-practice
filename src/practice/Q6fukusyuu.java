package practice;

public class Q6fukusyuu {

	public static void main(String[] args) {
		
    //税抜 980円の商品の税込価格（10%）を表示してください。
		
		int price = 980;
		int tax = (int) (price * 0.1);
		int total = price + tax;
		
		System.out.println("税込価格:" + total + "円");

	}

}

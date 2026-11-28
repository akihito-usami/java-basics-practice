package practice;

public class Q5fukusyuu {

	public static void main(String[] args) {
		
    /* コンビニの会計
		おにぎり 150円、お茶 130円、からあげ 220円を買いました。
		合計金額と、1000円札で払ったときのおつりを表示してください。*/
		
		//商品をそれぞれ定義する。
		
		int onigiri = 150;
		int tea = 130;
		int karaage = 220;
		int subtotal = onigiri + tea + karaage;
		int payment = 1000;
		int change = payment - subtotal;
		
		System.out.println("合計金額:" + subtotal + "円");
		System.out.println("おつり:" + change + "円");
		
		

	}

}

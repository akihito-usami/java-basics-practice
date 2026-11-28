package practice;

public class Q9fukusyuu {

	public static void main(String[] args) {

		/* 飲み会の会計が 12500円で、4人で割り勘します。
		 * 1人あたりの金額と、割り切れずに余る金額を表示してください。
		 */

		int total = 12500;
		int peple = 3;
		int subTotal = total / peple;
		int amari = total % peple;

		System.out.println("１人当たりの金額:" + subTotal);
		System.out.println("あまる金額:" + amari);

	}

}

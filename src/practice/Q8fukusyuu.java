package practice;

public class Q8fukusyuu {

	public static void main(String[] args) {
		/*自宅から駅まで徒歩 12分、電車で 25分、駅から会社まで 8分かかります。
		 * 通勤時間の合計と、往復の時間を表示してください。 */

		//各項目を定義
		int home = 12;
		int train = 25;
		int company = 8;

		int total = home + train + company;
		int aroundTotal = total * 2;

		System.out.println("通勤時間合計:" + total + "分");
		System.out.println("通勤往復時間:" + aroundTotal + "分");
	}

}

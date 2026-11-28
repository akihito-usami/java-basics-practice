package practice;

public class Q4 {

	public static void main(String[] args) {

		/*int[] scores = {78, 92, 45, 66, 88}; について、次の3つを表示してください。
		平均点（小数第1位まで）
		最高点と最低点
		60点未満の人数*/

		int[] scores = { 78, 92, 45, 66, 88 };

		//平均点を求める 全合計/人数
		//int score = (scores[0] + scores[1] + scores[2] + scores[3] + scores[4]);

		//人数が５人のため上記でも対応可能
		//100人の規模だと対応できないため以下へ編集

		int total = 0;
		int max = scores[0];
		int min = scores[0];
		int countBelow60 = 0;

		for (int i = 0; i < scores.length; i++) {

			total += scores[i];
			if (scores[i] > max) {
				max = scores[i];

			}
			if (scores[i] < min) {
				min = scores[i];

			}
			if (scores[i] < 60) {
				countBelow60++;
			}

		}
		System.out.println("平均点:" + (double) total / scores.length);
		System.out.println("最高点:" + max);
		System.out.println("最低点:" + min);
		System.out.println("60点未満の人数:" + countBelow60);

	}
}
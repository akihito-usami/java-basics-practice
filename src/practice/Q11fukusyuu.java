package practice;

public class Q11fukusyuu {

	public static void main(String[] args) {
		/*// 気温 int temp によって表示を変えます。
		 * 25度以上：半袖
		   15度以上：長袖
		   それ以外：コート*/

		int temp = 14;

		if (temp >= 25) {
			System.out.println("半袖");

		} else if (temp >= 15) {
			System.out.println("長袖");

		} else {
			System.out.println("コート");

		}

	}

}

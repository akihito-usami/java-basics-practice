package practice;

public class Q3 {

	public static void main(String[] args) {

		//1~30を順番に繰り返す処理　for分を使う
		//3と5の倍数ではFizzBuzz
		//3の倍数ではFizz
		//5の倍数ではBuzz

		for (int i = 1; i <= 30; i++) {

			if (i % 3 == 0 && i % 5 == 0) {
				System.out.println("FizzBuzz");

			} else if (i % 3 == 0) {
				System.out.println("Fizz");

			} else if (i % 5 == 0) {
				System.out.println("Buzz");

			} else {
				System.out.println(i);

			}

		}

	}

}

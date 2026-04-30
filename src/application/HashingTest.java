package application;

public class HashingTest {
	public static void main(String[] args) {
		Hashing<Integer> hashTable = new Hashing<>(11);

		int[] values = { 22, 1, 13, 11, 24, 33, 45, 5 };

		System.out.println("Test Linear");
		for (int val : values) {
			hashTable.Linear(val);
		}

		hashTable.printTable();

		System.out.println("Test Quadratic");
		Hashing<Integer> quadraticTable = new Hashing<>(11);
		for (int val : values) {
			quadraticTable.Quadratic(val);
		}

		quadraticTable.printTable();
	}
}

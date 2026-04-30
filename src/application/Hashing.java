package application;

public class Hashing<T> {
	T[] hash;
	int size;
	int capacity;
	int hit;
	int mis;

	public Hashing(int size) {
		this.size = size;
		this.hash = (T[]) new Object[size];
		this.capacity = 0;
		this.hit = 0;
		this.mis = 0;
	}

	public void add(T data) {
		if (capacity == size) {
			System.out.println("Error the Table is Full !!!");
			return;
		}

		int hashee = Math.abs(data.hashCode()) % size;

		for (int i = 0; i < size; i++) {
			int index = (hashee + i) % size;

			if (hash[index] == null) {
				hash[index] = data;
				capacity++;
				mis++;
				System.out.println("Insert " + data + " at index " + index);
				return;
			} else {
				hit++;
			}
		}

		System.out.println("Error with Insertion");
	}

	public void Linear(T data) {
		if (capacity == size) {
			System.out.println("Error the Table is Full !!!");
			return;
		}

		int hashee = Math.abs(data.hashCode()) % size;

		for (int i = 0; i < size; i++) {
			int index = (hashee + i) % size;

			if (hash[index] == null) {
				hash[index] = data;
				capacity++;
				mis++;
				System.out.println("Linear -  Insert " + data + " at index " + index);
				return;
			} else if (hash[index].equals(data)) {
				System.out.println("Linear - Duplicatee " + data + " at index " + index);
				return;
			} else {
				hit++;
			}
		}

		System.out.println("Error (Linear): Table is full !!!");
	}

	public void Quadratic(T data) {
		if (capacity == size) {
			System.out.println("Error the Table is Full !!!");
			return;
		}

		int hashee = Math.abs(data.hashCode()) % size;

		for (int i = 0; i < size; i++) {
			int index = (hashee + i * i) % size;

			if (hash[index] == null) {
				hash[index] = data;
				capacity++;
				mis++;
				System.out.println("Quadratic - Inserted " + data + " at index " + index);
				return;
			} else if (hash[index].equals(data)) {
				System.out.println("Quadratic - Duplicate " + data + " at index " + index);
				return;
			} else {
				hit++;
			}
		}

		System.out.println("Error (Quadratic): Table is full!");
	}

	public void printTable() {
		System.out.println("\nThe Hash Table :- ");
		for (int i = 0; i < size; i++) {
			System.out.println("Index " + i + ": " + hash[i]);
		}
		System.out.println("Hits: " + hit + ", Misses: " + mis + "\n");
	}
}
package application;

public class LinkedList<T extends Comparable<T>> {

	Node<T> head;

	// method to print all item of linked list
	public String traversl() {
		Node<T> curr = head;
		String print = "Head ---> ";
		while (curr != null) {
			print += curr.getData() + " ---> ";
			curr = curr.getNext();
		}
		return print + " null";
	}

	// method to print all item of linked list back
	public String reverse() {
		return reverseback(head) + " --->  null";
	}

	private String reverseback(Node<T> node) {
		if (node == null) {
			return "Head ";
		}
		return reverseback(node.getNext()) + " ---> " + node.getData();
	}

	// method to insert a value 4 cases
	public void insert(T data) {
		Node<T> newnode = new Node<>(data);
		Node<T> prev = null;
		Node<T> curr = head;

		// insert if hear = null
		if (head == null) {
			head = newnode;
			return;
		}

		// insert at first
		if (newnode.compareTo(data) < 0) {
			head.setNext(newnode);
			newnode = head;
			return;
		}

		// insert at last or at mid
		for (; curr != null && curr.compareTo(newnode) < 0; prev = curr, curr = curr.getNext())
			;

		if (prev != null) {
			prev.setNext(newnode);
			newnode.setNext(curr);
		}
	}

	// method to search an item
	public boolean Search(T data) {
		Node<T> curr = head;
		while (curr != null) {
			if (curr.compareTo(data) == 0) {
				return true;
			}
			curr = curr.getNext();
		}

		return false;

	}

	// method to search an item to deleted it
	public boolean Delete(T data) {
		if (head == null) {
			return false; // item not found
		}

		// delete from the first
		if (head.compareTo(new Node<>(data)) == 0) {
			head = head.getNext();
			return true;
		}

		Node<T> prev = null;
		Node<T> curr = head;

		// delete at last or at mid
		while (curr != null && curr.compareTo(data) != 0) {
			prev = curr;
			curr = curr.getNext();
		}

		// item not found
		if (curr == null) {
			return false; // item not found
		}

		// item found, delete it
		prev.setNext(curr.getNext());
		return true;
	}

	// method to display the length of linked list
	public int Size() {
		int length = 0;
		Node<T> curr = head;
		while (curr != null) {

			length++;
			curr = curr.getNext();
		}

		return length;
	}

	// method to delete all item in the linked list
	public void Deleteall() {
		head = null;
	}

}

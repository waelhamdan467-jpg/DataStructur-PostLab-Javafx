package application;

public class DLinkedList<T extends Comparable<T>> {

	DNode<T> head;
	DNode<T> dummy = new DNode<>(null);

	public DLinkedList() {
		dummy.setNext(dummy);
		dummy.setPrev(dummy);
		head = dummy;
	}

	// method to print all item
	public String Traverse() {
		DNode<T> curr = head.getNext();
		String print = "Head --->  dummy  <===> ";
		while (curr != dummy) {
			print += curr.getData() + " <====> ";
			curr = curr.getNext();
		}
		return print + " dummy ";
	}

	// method to insert item ( sorted )
	public void insert(T data) {
		DNode<T> curr = head.getNext();
		DNode<T> newnode = new DNode<>(data);

		if (curr == dummy) { // List is Empty
			newnode.setNext(dummy);
			newnode.setPrev(dummy);
			dummy.setNext(newnode);
			dummy.setPrev(newnode);
			return;
		}

		while (curr != dummy && curr.getData().compareTo(data) < 0) { // the list is not Empty
			curr = curr.getNext();// العنصر المضاف سيكون قبل النود التي يؤشر عليها الكيرنت
		}

		// newnode سيتم إدراجها قبل curr
		newnode.setNext(curr);
		newnode.setPrev(curr.getPrev());
		curr.getPrev().setNext(newnode);
		curr.setPrev(newnode);

	}

	// method to delete an item
	public Boolean delete(T data) {
		DNode<T> curr = head.getNext();

		if (data == null)
			return false;

		if (curr == dummy) {
			return false;
		}
		while (curr != dummy) {
			if (curr.getData().compareTo(data) == 0) {
				curr.getPrev().setNext(curr.getNext());
				curr.getNext().setPrev(curr.getPrev());
				return true;
			}
			curr = curr.getNext();
		}
		return false;
	}

	// method to search an item
	public boolean search(T data) {

		DNode<T> curr = head.getNext();
		if (data == null) {
			return false;
		}
		if (curr == dummy) {
			return false;
		}
		while (curr != null) {
			if (curr.getData().compareTo(data) == 0) {
				return true;
			}
			curr = curr.getNext();
		}
		return false;
	}

	// method to display the length of linked list
	public int length() {
		int size = 0;
		DNode<T> curr = head.getNext();
		if (curr == dummy) {
			return 0;
		}
		while (curr != dummy) {
			size++;
			curr = curr.getNext();
		}
		return size;
	}

	// method to print the list as back
	public String Traverseback() {
		return "Head --->  dummy  <===> " + Traversebackhelp(dummy.getPrev()) + " dummy ";
	}

	private String Traversebackhelp(DNode<T> curr) {
		if (curr == dummy) {
			return "";
		}
		return curr.getData() + " <====> " + Traversebackhelp(curr.getPrev());
	}

	// method to delete all item in the list
	public void deletall() {
		dummy.setNext(dummy);
		dummy.setPrev(dummy);
	}

	// method to Remove Duplicate in the linked list
	public boolean RemoveDuplicate() {
		if (head.getNext() == dummy) { // القائمة فارغة
			return false;
		}
		DNode<T> curr1 = head.getNext();
		while (curr1 != dummy) {
			DNode<T> curr2 = curr1.getNext();
			while (curr2 != dummy) {
				DNode<T> nextNode = curr2.getNext(); // تخزين العنصر الثاني قبل الحذف
				if (curr1.getData() != null && curr2.getData() != null
						&& curr1.getData().compareTo(curr2.getData()) == 0) {
					// حذف العقدة المكررة
					curr2.getPrev().setNext(curr2.getNext());
					curr2.getNext().setPrev(curr2.getPrev());
				}
				curr2 = nextNode;
			}
			curr1 = curr1.getNext();
		}
		return true;
	}
}

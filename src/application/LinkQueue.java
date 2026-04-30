package application;

public class LinkQueue<T extends Comparable<T>> implements Queueinterface<T> {

	private Node<T> first;
	private Node<T> last;

	@Override
	public void enqueue(T data) {
		Node<T> newNode = new Node<T>(data);
		if (isEmpty()) {
			first = newNode;
		} else {
			last.setNext(newNode);
		}
		last = newNode;
	}

	@Override
	public T dequeue() {
		T front = getfront();
		if (!isEmpty()) {
			first = first.getNext();
		}
		if (first == null) {
			last = null;
		}
		return front;
	}

	@Override
	public T getfront() {
		if (!isEmpty()) {
			return first.getData();
		}
		return null;
	}

	@Override
	public void clear() {
		first = null;
		last = null;
	}

	@Override
	public boolean isEmpty() {
		return (first == null) && (last == null);
	}

	public String toString() {
		Node<T> curr = first;
		String queue = " Top --> ";
		while(curr != null) {
			queue += " [ " + curr.getData() +" ]--> ";
			curr = curr.getNext();
		}
		return queue + " Null ";
	}
	


}

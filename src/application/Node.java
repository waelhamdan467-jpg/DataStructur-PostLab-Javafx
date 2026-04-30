package application;

public class Node<T extends Comparable<T>> implements Comparable<T> {

	private T data;
	private Node<T> next;
	private int nextt ;
	
	
	public int getNextt() {
		return nextt;
	}

	public void setNextt(int nextt) {
		this.nextt = nextt;
	}

	public Node(T data, int nextt) {
		 this.data = data;
		 this.nextt = nextt;
		 } 

	public Node(T data) {
		this.data = data;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public Node<T> getNext() {
		return next;
	}

	public void setNext(Node<T> next) {
		this.next = next;
	}

	@Override
	public String toString() {
		return "Node [data=" + data + ", next=" + next + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Node) {
			return data.equals(((Node) obj).data);
		}
		return false;
	}

	@Override
	public int compareTo(T o) {
		return this.data.compareTo(o);
	}

	public int compareTo(Node<T> o) {
		return ((Comparable) data).compareTo((Comparable) o.data);
		// return this.data.compareTo(o.getData());;
	}

}

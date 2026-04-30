package application;

public class DNode<T extends Comparable<T>> implements Comparable<T> {

	private T data;
	private DNode<T> next;
	private DNode<T> prev;

	public DNode(T data) {
		this.data = data;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public DNode<T> getNext() {
		return next;
	}

	public void setNext(DNode<T> next) {
		this.next = next;
	}

	public DNode<T> getPrev() {
		return prev;
	}

	public void setPrev(DNode<T> prev) {
		this.prev = prev;
	}

	@Override
	public String toString() {
		return "DNode [data=" + data + ", next=" + next + ", prev=" + prev + "]";
	}

	

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof DNode) {
			DNode<T> newnode = (DNode<T>) obj;
			if (this.data == null && newnode.data == null) {
				return true;
			} else if (this.data != null) {
				return this.data.equals(newnode.data);
			}
		}
		return false;
	}

	@Override
	public int compareTo(T o) {
		// TODO Auto-generated method stub
		return 0;
	}

}

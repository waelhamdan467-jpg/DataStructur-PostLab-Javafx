package application;

public interface Queueinterface<T> {

	void enqueue(T data);

	public T dequeue();

	public T getfront();

	public void clear();

	public boolean isEmpty();
}

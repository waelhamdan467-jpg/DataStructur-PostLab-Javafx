package application;

public interface StackInterface<T> {

	void puch(T data);

	public T pop();

	public T peek();

	public void clear();

	public boolean isEmpty();

}

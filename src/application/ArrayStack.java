package application;

public class ArrayStack<T> implements StackInterface<T> {

	private T[] s;
	private int top = -1;

	public ArrayStack(int capacity) {
		s = (T[]) new Object[capacity];
	}

	@Override
	public void puch(T data) {
		if (top < s.length - 1) {
			s[++top] = data;
		} else {
			System.out.println("Stack Overflow ");
		}
	}

	@Override
	public T pop() {
		if (!isEmpty()) {
			return s[top--];
		}
		return null;
	}

	@Override
	public T peek() {
		if (!isEmpty())
			return s[top];
		return null;
	}

	@Override
	public void clear() {
		top = -1;
	}

	@Override
	public boolean isEmpty() {
		return top == -1;
	}

	public String toString() {
		String res = "Top-->";
		for (int i = top; i >= 0; i--)
			res += " [ " + s[i] + " ]--> ";
		return res + " Null";
	}
	
	/*
	int x = 0;
	int j = 0;
	for (int i = 2; i <= n; i = i * 2) 
	if (i % 2 != 0) 
	 for (j = 0; j < i; j++)
	 for (int k = 0; k < j; k++)
	 x++;
	else 
	 for ( ; j < i; j++)
	 x++;
	 
	 */

}

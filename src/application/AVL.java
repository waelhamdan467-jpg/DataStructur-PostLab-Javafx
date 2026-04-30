package application;

public class AVL<T extends Comparable<T>> {

	private TNode<T> root;

	public boolean isEmpty() {
		return root == null;
	}

	// insert to AVL tree
	public void insert(T data) {
		root = insert(root, data);
	}

	private TNode<T> insert(TNode<T> node1, T data) {
		if (node1 == null)
			return new TNode<>(data);

		if (data.compareTo(node1.getData()) < 0) {
			node1.setLeft(insert(node1.getLeft(), data));
		} else if (data.compareTo(node1.getData()) > 0) {
			node1.setRight(insert(node1.getRight(), data));
		} else {
			return node1;
		}

		return Balance(node1);
	}

	// Delete AVL tree
	public void delete(T data) {
		root = deleteRecursive(root, data);
	}

	private TNode<T> deleteRecursive(TNode<T> node1, T data) {
		if (node1 == null)
			return null;

		if (data.compareTo(node1.getData()) < 0) {
			node1.setLeft(deleteRecursive(node1.getLeft(), data));
		} else if (data.compareTo(node1.getData()) > 0) {
			node1.setRight(deleteRecursive(node1.getRight(), data));
		} else {

			if (node1.getLeft() == null || node1.getRight() == null) {
				TNode<T> temp;
				if (node1.getLeft() != null) {
					temp = node1.getLeft();
				} else {
					temp = node1.getRight();
				}
				node1 = temp;
			} else {
				TNode<T> successor = mine(node1.getRight());
				node1.setData(successor.getData());
				node1.setRight(deleteRecursive(node1.getRight(), successor.getData()));
			}
		}

		if (node1 == null)
			return null;

		return Balance(node1);
	}

	private TNode<T> mine(TNode<T> node1) {
		TNode<T> curr = node1;
		while (curr.getLeft() != null) {
			curr = curr.getLeft();
		}
		return curr;
	}

	private int height(TNode<T> node1) {
		if (node1 == null)
			return 0;
		return 1 + Math.max(height(node1.getLeft()), height(node1.getRight()));
	}

	private int HeightDifferent(TNode<T> node1) {
		if (node1 == null)
			return 0;
		return height(node1.getLeft()) - height(node1.getRight());
	}

	private TNode<T> Balance(TNode<T> node1) {
		int balance = HeightDifferent(node1);

		if (balance > 1) {
			if (HeightDifferent(node1.getLeft()) >= 0) {
				return rotatRight(node1);
			} else {
				return rotateLeftRight(node1);
			}
		}

		if (balance < -1) {
			if (HeightDifferent(node1.getRight()) <= 0) {
				return rotatLeft(node1);
			} else {
				return rotateRightLeft(node1);
			}
		}
		return node1;
	}

	private TNode<T> rotatRight(TNode<T> node2) {
		TNode<T> temp = node2.getLeft();
		TNode<T> transfer = temp.getRight();

		temp.setRight(node2);
		node2.setLeft(transfer);

		return temp;
	}

	private TNode<T> rotatLeft(TNode<T> node2) {
		TNode<T> temp = node2.getRight();
		TNode<T> transfer = temp.getLeft();

		temp.setLeft(node2);
		node2.setRight(transfer);

		return temp;
	}

	private TNode<T> rotateRightLeft(TNode<T> node2) {
		node2.setRight(rotatRight(node2.getRight()));
		return rotatLeft(node2);
	}

	private TNode<T> rotateLeftRight(TNode<T> node2) {
		node2.setLeft(rotatLeft(node2.getLeft()));
		return rotatRight(node2);
	}

	public int height() {
		return height(root);
	}

	public void printInOrder() {
		InOrder(root);
		System.out.println();
	}

	private void InOrder(TNode<T> node1) {
		if (node1 != null) {
			InOrder(node1.getLeft());
			System.out.print(node1.getData() + " ");
			InOrder(node1.getRight());
		}
	}
}
package application;

public class BST<T extends Comparable<T>> {

	TNode<T> root;

	public boolean isEmpty() {
		return root == null;
	}

	public void insert(T data) {
		if (isEmpty()) {
			root = new TNode<T>(data);
		} else {
			insert(data, root);
		}
	}

	private void insert(T data, TNode<T> node) {
		if (data.compareTo(node.getData()) < 0) {
			if (!node.hasLeft()) {
				node.setLeft(new TNode<T>(data));
			} else {
				insert(data, node.getLeft());
			}
		} else {
			if (!node.hasRight()) {
				node.setRight(new TNode<T>(data));
			} else {
				insert(data, node.getRight());
			}
		}
	}

	public boolean search(T data) {
		return search(root, data);
	}

	private boolean search(TNode<T> node, T data) {
		if (node == null) {

			return false;
		}

		int cmp = data.compareTo(node.getData());

		if (cmp == 0) {

			return true;
		} else if (cmp < 0) {

			return search(node.getLeft(), data);
		} else {

			return search(node.getRight(), data);
		}
	}

	private int height(TNode node) {
		if (node == null) {
			return 0;
		}
		if (node.isLeaf()) {
			return 1;
		}

		int left = 0;
		int right = 0;

		if (node.hasLeft()) {
			left = height(node.getLeft());
		}
		if (node.hasRight()) {
			right = height(node.getRight());
		}

		if (left > right) {
			return left + 1;
		} else {
			return right + 1;
		}
	}

	public int height() {
		return height(root);
	}

	private int depth(TNode<T> root, T data, int level) {
		if (root == null) {
			return -1;
		}

		if (root.getData().equals(data)) {
			return level;
		}

		int left = depth(root.getLeft(), data, level + 1);

		if (left != -1)
			return left;

		return depth(root.getRight(), data, level + 1);
	}

	public int depth(T data) {
		return depth(root, data, 0);
	}

	public int countLeaf() {
		return countLeaf(root);
	}

	private int countLeaf(TNode<T> node) {
		if (node == null)
			return 0;

		if (node.isLeaf())
			return 1;

		return countLeaf(node.getLeft()) + countLeaf(node.getRight());
	}

	public TNode Delete(T node) {

		TNode<T> curr = root;
		TNode<T> parent = root;
		boolean isleft = false;

		if (root == null) {
			return null;
		}

		while (curr != null && !curr.getData().equals(node)) {
			parent = curr;
			if (node.compareTo(curr.getData()) < 0) {
				curr = curr.getLeft();
				isleft = true;
			} else {
				curr = curr.getRight();
				isleft = false;
			}
		}
		// case0 : the target is null
		if (curr == null) {
			return null;
		}
		// case1 : the target is leaf
		if (curr.isLeaf()) {
			if (curr == root) {
				root = null;
			} else if (isleft) {
				parent.setLeft(null);
			} else {
				parent.setRight(null);
			}
			// case2: the target has one child
		} else if (curr.hasLeft()) {
			if (curr == root) {
				root = curr.getLeft();
			} else if (isleft) {
				parent.setLeft(curr.getLeft());
			} else {
				parent.setRight(curr.getLeft());
			}

		} else if (curr.hasRight()) {
			if (curr == root) {
				root = curr.getRight();
			} else if (isleft) {
				parent.setLeft(curr.getRight());
			} else {
				parent.setRight(curr.getRight());
			}
			// case3: the target has two child
		} else {
			TNode<T> successor = getSuccessor(curr);
			if (curr == root) {
				root = successor;
			} else if (isleft) {
				parent.setLeft(successor);
			} else {
				parent.setRight(successor);
			}
			successor.setLeft(curr.getLeft());

		}

		return curr;
	}

	private TNode getSuccessor(TNode node) {
		TNode parentOfSuccessor = node;
		TNode successor = node;
		TNode current = node.getRight();

		while (current != null) {
			parentOfSuccessor = successor;
			successor = current;
			current = current.getLeft();
		}
		if (successor != node.getRight()) { // fix successor connections
			parentOfSuccessor.setLeft(successor.getRight());
			successor.setRight(node.getRight());
		}
		return successor;
	}

	public String InOrderTraversal() {
		StringBuilder soso = new StringBuilder();
		inOrderTraverse(root, soso);
		return soso.toString();
	}

	private void inOrderTraverse(TNode<T> node, StringBuilder stringee) {
		if (node != null) {
			inOrderTraverse(node.getLeft(), stringee);
			stringee.append(node.getData()).append(" --> ");
			inOrderTraverse(node.getRight(), stringee);
		}
	}

	public String PreOrderTraversal() {
		StringBuilder soso = new StringBuilder();
		preOrderTraverse(root, soso);
		return soso.toString();
	}

	private void preOrderTraverse(TNode<T> node, StringBuilder stringeee) {
		if (node != null) {
			stringeee.append(node.getData()).append(" --> ");
			preOrderTraverse(node.getLeft(), stringeee);
			preOrderTraverse(node.getRight(), stringeee);
		}
	}

	public String PostOrderTraversal() {
		StringBuilder soso = new StringBuilder();
		postOrderTraverse(root, soso);
		return soso.toString();
	}

	private void postOrderTraverse(TNode<T> node, StringBuilder stringee) {
		if (node != null) {
			postOrderTraverse(node.getLeft(), stringee);
			postOrderTraverse(node.getRight(), stringee);
			stringee.append(node.getData()).append(" --> ");
		}
	}

}

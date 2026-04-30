package application;

public class CursorArray<T extends Comparable<T>> {
	private CNode<T>[] cursorArray;

	// Constructor
	public CursorArray(int Cap) {
		cursorArray = new CNode[Cap];
		initialization();
	}

	private void initialization() {
		for (int i = 0; i < cursorArray.length - 1; i++)
			cursorArray[i] = new CNode<>(null, i + 1);
		cursorArray[cursorArray.length - 1] = new CNode<>(null, 0);
	}

	public int malloc() {
		int p = cursorArray[0].getNext();
		cursorArray[0].setNext(cursorArray[p].getNext());
		return p;
	}

	public void free(int p) {
		cursorArray[p].setNext(cursorArray[0].getNext());
		cursorArray[0].setNext(p);
	}

	public boolean isNull(int l) {
		return cursorArray[l] == null;
	}

	public boolean isEmpty(int l) {
		return cursorArray[l].getNext() == 0;
	}

	public boolean isLast(int p) {
		return cursorArray[p].getNext() == 0;
	}

	public int createList() {
		int l = malloc();
		if (l == 0)
			System.out.println("Error: Out of space!!!");
		else
			cursorArray[l] = new CNode<>(null, 0);
		return l;
	}

	// method add the first
	public void insertAtHead(T data, int l) {
		if (isNull(l))
			return;
		int p = malloc();
		if (p != 0) {
			cursorArray[p] = new CNode<>(data, cursorArray[l].getNext());
			cursorArray[l].setNext(p);
		} else {
			System.out.println("Error: Out of space!!!");
		}
	}

	// method print the cursor array
	public String traverseList(int l) {
		String print = "";
		print = print + "list_ " + l + " --> ";
		while (!isNull(l) && !isEmpty(l)) {
			l = cursorArray[l].getNext();
			print = print + cursorArray[l] + " --> ";
		}
		return print + " null ";
	}

	public int find(T data, int l) {
		while (!isNull(l) && !isEmpty(l)) {
			l = cursorArray[l].getNext();
			if (cursorArray[l].getData().equals(data))
				return l;
		}
		return -1;
	}

	public int findPrevious(T data, int l) {
		while (!isNull(l) && !isEmpty(l)) {
			if (cursorArray[cursorArray[l].getNext()].getData().equals(data))
				return l;
			l = cursorArray[l].getNext();
		}
		return -1;
	}

	public void delete(T data, int l) {
		int p = findPrevious(data, l);
		if (p != -1) {
			int c = cursorArray[p].getNext();
			cursorArray[p].setNext(cursorArray[c].getNext());
			free(c);
		}
	}

	public void insertLastRecursive(T data, int l) {
		if (cursorArray[l].getNext() != 0) {
			insertLastRecursive(data, cursorArray[l].getNext());
		} else {
			int p = malloc();
			if (p != 0) {
				cursorArray[p] = new CNode<>(data, 0);
				cursorArray[l].setNext(p);
			} else {
				System.out.println("Error: Out of space");
			}
		}
	}

	public void insertLast(T data, int l) {
		int p = malloc();
		if (p != 0) {
			cursorArray[p] = new CNode<>(data, 0);
			while (cursorArray[l].getNext() != 0) {
				l = cursorArray[l].getNext();
			}
			cursorArray[l].setNext(p);
		} else {
			System.out.println("Error: Out of space");
		}
	}

	public T deleteFirst(int l) {
		if (cursorArray[l].getNext() != 0) {
			int nono = cursorArray[l].getNext();
			cursorArray[l].setNext(cursorArray[nono].getNext());
			T data = cursorArray[nono].getData();
			free(nono);
			return data;
		}
		return null;
	}

	public void print() {
		System.out.println("Index \t Data");
		for (int i = 0; i < cursorArray.length; i++) {
			System.out.println(i + "\t" + cursorArray[i]);
		}
	}

	public void clear(int l) {
		while (cursorArray[l].getNext() != 0) {
			deleteFirst(l);
		}
	}

	public void clearRecursive(int l) {
		if (cursorArray[l].getNext() != 0) {
			int nono = cursorArray[l].getNext();
			cursorArray[l].setNext(cursorArray[nono].getNext());
			free(nono);
			clearRecursive(l);
		}
	}

	public T deleteLast(int l) {
		if (isEmpty(l)) {
			System.out.println("Error: List is empty!");
			return null;
		}
		int prev = l;
		int curr = cursorArray[l].getNext();
		while (cursorArray[curr].getNext() != 0) {
			prev = curr;
			curr = cursorArray[curr].getNext();
		}
		T data = cursorArray[curr].getData();
		cursorArray[prev].setNext(0);
		free(curr);
		return data;
	}

	// method to search a data
	public String search(T data, int l) {
		while (!isNull(l) && !isEmpty(l)) {
			l = cursorArray[l].getNext();
			if (cursorArray[l].getData().equals(data))
				return "Found";
		}
		return "Not Found";
	}

	public String mergeSort(int l) {
        if (isEmpty(l) || cursorArray[l].getNext() == 0)
            return "";
        int middle = getMiddle(l);
        int right = cursorArray[middle].getNext();
        cursorArray[middle].setNext(0);
        mergeSort(l);
        mergeSort(right);
        merge(l, right);
        return "Sorted";
    }

    public int getMiddle(int l) {
        int slow = l, fast = l;
        while (cursorArray[fast].getNext() != 0 && cursorArray[cursorArray[fast].getNext()].getNext() != 0) {
            slow = cursorArray[slow].getNext();
            fast = cursorArray[cursorArray[fast].getNext()].getNext();
        }
        return slow;
    }

    public void merge(int left, int right) {
        int temp = createList(), current = temp;
        while (left != 0 && right != 0) {
            if (cursorArray[left].getData() == null || cursorArray[right].getData() == null) {
                break; // Avoid NullPointerException
            }
            if (cursorArray[left].getData().compareTo(cursorArray[right].getData()) <= 0) {
                cursorArray[current].setNext(left);
                left = cursorArray[left].getNext();
            } else {
                cursorArray[current].setNext(right);
                right = cursorArray[right].getNext();
            }
            current = cursorArray[current].getNext();
        }
        cursorArray[current].setNext(left != 0 ? left : right);
    }

	public String size(int l) {
		int count = 0;
		while (!isNull(l) && !isEmpty(l)) {
			l = cursorArray[l].getNext();
			count++;
		}
		return "Size: " + count;
	}

	public int findIndex(T data, int l) {
		while (!isNull(l) && !isEmpty(l)) {
			l = cursorArray[l].getNext();
			if (cursorArray[l].getData().equals(data))
				return l;
		}
		return -1;
	}

	public String swap(int l, T data1, T data2) {
		int node1 = findIndex(data1, l);
		int node2 = findIndex(data2, l);

		if (node1 == -1 || node2 == -1) {
			return "Swap Failed";
		}

		T temp = cursorArray[node1].getData();
		cursorArray[node1].setData(cursorArray[node2].getData());
		cursorArray[node2].setData(temp);
		return "Swapped";
	}
}

package bst;

import java.util.ArrayList;
import java.util.Comparator;

public class BinarySearchTree<E> {
	private BinaryNode<E> root;
	int size = 0;
	private Comparator<E> comparator;

	public Node<E> getRoot() {
		return this.root;
	}

	/**
	 * Constructs an empty binary search tree.
	 */
	public BinarySearchTree() {
		this((a,b)->((Comparable<E>)a).compareTo(b));
	}

	/**
	 * Constructs an empty binary search tree, sorted according to the specified comparator.
	 */
	public BinarySearchTree(Comparator<E> comparator) {

		this.comparator = comparator;
	}

	/**
	 * Inserts the specified element in the tree if no duplicate exists.
	 *
	 * @param e element to be inserted
	 * @return true if the element was inserted
	 */
	public boolean add(E e) {
		if (getRoot() == null) {
			root=new BinaryNode<>(e);
			size++;
			return true;
		}
		boolean inserted= add(root,e);
		if (inserted){
			size++;
		}
		return inserted;
	}

	private boolean add (BinaryNode<E> node, E e){

		int compareResult= comparator.compare(e, node.element);

		if (compareResult == 0) {
			return false;
		} else if (compareResult < 0) {
			if(node.left==null) {
				node.left = new BinaryNode<>(e);
				return true;
			}
			return add(node.left,e);
		} else {
			if(node.right==null) {
				node.right = new BinaryNode<>(e);
				return true;
			}
			return add(node.right,e);
		}
	}




	/**
	 * Computes the height of tree.
	 * @return the height of the tree
	 */
	public int height() {
		return 0;
	}

	/**
	 * Returns the number of elements in this tree.
	 * @return the number of elements in this tree
	 */
	public int size() {
		return this.size;
	}

	/**
	 * Removes all the elements from this list.
	 */
	public void clear() {

	}

	/**
	 * Builds a complete tree from the elements in the tree.
	 */
	public void rebuild() {
	}

	public ArrayList<E> toArray() {
		return null;
	}
	/*
	 * Adds all elements from the tree rooted at n in inorder to the list sorted.
	 */
	private ArrayList<E> toArray(BinaryNode<E> n, ArrayList<E> sorted) {
		return null;
	}

	/*
	 * Builds a complete tree from the elements from position first to
	 * last in the list sorted.
	 * Elements in the list a are assumed to be in ascending order.
	 * Returns the root of tree.
	 */
	private BinaryNode<E> buildTree(ArrayList<E> sorted, int first, int last) {
		return null;
	}

    public ArrayList<E>  preOrdered() {
		return null;
	}

    static class BinaryNode<E> implements Node<E> {
		E element;
		BinaryNode<E> left;
		BinaryNode<E> right;

		private BinaryNode(E element) {
			this.element = element;
		}

		@Override
		public E getValue() {
			return this.element;
		}

		@Override
		public Node<E> getLeft() {
			return this.left;
		}

		@Override
		public Node<E> getRight() {
			return this.right;
		}
	}
	
}

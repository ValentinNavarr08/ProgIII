package ProgramacionIII.tp1;

import com.sun.java.swing.plaf.windows.WindowsDesktopIconUI;

public class MySimpleLinkedList<T> {
	
	private ProgramacionIII.tp1.Node<T> first;
	private int size;
	
	public MySimpleLinkedList() {
		this.first = null;
		this.size = 0;
	}
	
	public void insertFront(T info) {
		Node<T> tmp = new Node<T>(info,null);
		tmp.setNext(this.first);
		this.first = tmp;
		this.size = size++;
	}
	
	public T extractFront() {
		return first.getInfo();
	}

	public boolean isEmpty() {
		if (this.first == null)
			return true;
		return false;
	}
	
	public T get(int index) {
		int i = 0;
		 Node<T> current = first;
		return null;
	}
	
	public int size() {
		return size;
	}

	public int indexOf(T nodo){

		return -1;
	}
	
	@Override
	public String toString() {
		// TODO
		return "";
	}

}

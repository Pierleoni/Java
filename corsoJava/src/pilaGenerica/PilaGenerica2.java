package pilaGenerica;

import java.util.LinkedList;

public class PilaGenerica2<E> {
	private LinkedList<E> anotherList;

	
	
	
	
	public PilaGenerica2() {
		this.anotherList = new LinkedList<E>();
	}
	
	
	public LinkedList<E> getAnotherList() {
		return anotherList;
	}

	public void add(E element) {
		anotherList.addLast(element);
	};

	public E remove() {
		return anotherList.removeLast();
	};
	




	@Override
	public String toString() {
		return "PilaGenerica2 :{ anotherList : " + getAnotherList() + "}";
	}
	
	
	
	

}

package dsaa.lab02;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class OneWayLinkedList<E> implements IList<E> {

	private class Element { // Listedeki her bir node'u ifade ediyor
		public Element(E e) {
			this.object = e;
		}

		E object; // Orijinal veriyi tutuyor
		Element next = null; // Sıradaki elemanın pointerını tutuyor
	}

	Element sentinel; // Yalancı node olarak en başta duruyor. Böylece aslında bunun tuttuğu pointer
						// ilk gerçek elemanın oluyor.
	int size; // Listedeki eleman sayısı

	private class InnerIterator implements Iterator<E> {
		Element current; // mevcut node'u tutuyor

		public InnerIterator() {
			current = sentinel.next; // current burada sentinel'dan bir sonraki elemanı tanımlıyor.
		}

		@Override
		public boolean hasNext() { // current'tan sonra başka eleman varsa true yoksa false döndürüyor (current
									// pointer)
			if (current != null) {
				return true;
			}
			return false;
		}

		@Override
		public E next() {
			if (!hasNext())
				throw new NoSuchElementException();
			E value = current.object; // current'ın tuttuğu pointerın gösterdiği asıl değer
			current = current.next; // sıradaki node'a geçer

			return value;
		}
	}

	public OneWayLinkedList() {
		sentinel = new Element(null); // sentinal node ile boş bir liste oluşturur
		size = 0;
	}

	@Override
	public Iterator<E> iterator() {
		return new InnerIterator();
	}

	@Override
	public ListIterator<E> listIterator() {
		throw new UnsupportedOperationException();
	}

	@Override
	public boolean add(E e) {
		Element temp = new Element(e); // e değerinde yeni bir node oluşturur
		Element pointer = sentinel;

		while (pointer.next != null) { // sonuncu node'u buluyor
			pointer = pointer.next;
		}

		pointer.next = temp; // listenin sonunu temp ile işaretledik
		size++;
		return true;
	}

	@Override
	public void add(int index, E element) throws NoSuchElementException {
		if (index < 0 || index > size)
			throw new NoSuchElementException();

		Element temp = new Element(element);
		Element pointer = sentinel;

		for (int i = 0; i < index; i++) { // indexten önceki node'u buluyor
			pointer = pointer.next;
		}

		temp.next = pointer.next; // Tempi oraya işaretliyor
		pointer.next = temp; // araya eklediğimiz elemanın pointerını önceki eleman kaydediyor
		size++; // yeni eleman eklendiği için büyüklük 1 arttı
		;
	}

	@Override
	public void clear() {
		sentinel.next = null; // sentinel'den sonraki elemanı null yaparak tüm listeyi temizliyor.
		size = 0;
	}

	@Override
	public boolean contains(E element) { // elementin listede olup olmadığını test ediyor

		if (indexOf(element) != -1) {
			return true;
		}
		return false;
	}

	@Override
	public E get(int index) throws NoSuchElementException { // girilen indexteki elemanı döndürüyor
		if (index < 0 || index >= size)
			throw new NoSuchElementException();

		Element temp = sentinel.next;

		for (int i = 0; i < index; i++) {
			temp = temp.next;
		}
		return temp.object;
	}

	@Override
	public E set(int index, E element) throws NoSuchElementException { // girilen indexteki elemanı değiştiriyor
		if (index < 0 || index >= size)
			throw new NoSuchElementException();

		Element temp = sentinel.next;

		for (int i = 0; i < index; i++) {
			temp = temp.next;
		}
		E oldData = temp.object;
		temp.object = element;
		return oldData;
	}

	@Override
	public int indexOf(E element) { // elemanın indexini döndürüyor. Yoksa -1
		Element temp = sentinel.next;
		int count = 0;

		while (temp != null) {
			if (temp.object.equals(element)) {
				return count;
			}
			temp = temp.next;
			count++;
		}
		return -1;
	}

	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	@Override
	public E remove(int index) throws NoSuchElementException {
		if (index < 0 || index >= size)
			throw new NoSuchElementException();
		Element temp = sentinel;
		for (int i = 0; i < index; i++) {
			temp = temp.next; // silinmek istenen node'dan bir öncekine geliyor
		}
		Element toDelete = temp.next;
		temp.next = toDelete.next;
		size--;
		return toDelete.object;
	}

	@Override
	public boolean remove(E e) {
		Element temp = sentinel;
		while (temp.next != null) {
			if (temp.next.object.equals(e)) {
				temp.next = temp.next.next;
				size--;
				return true;
			}
			temp = temp.next;
		}
		return false;
	}

	@Override
	public int size() {
		return size;
	}
}

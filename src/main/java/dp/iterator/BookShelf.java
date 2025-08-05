package dp.iterator;

import java.util.Iterator;

public class BookShelf implements Iterable<Book> {
	private Book[] books; //도서 배령
	private int last = 0; //배열의 인덱스
	
	public BookShelf(int maxsize) { //배열 생석
		this.books = new Book[maxsize];
	}
	
	public Book getBookAt(int index) {
		return books[index];
	}
	
	public void appendBook(Book book) {
		this.books[last] = book;
		last ++;
	}
	
	public int getLength()	 {   //저장된 책의 수량
		return last;
	}

	@Override
	public Iterator<Book> iterator() {
		return new BookShelfIterator(this);
	}

}

package dev.ravi.spring_1.repository;

import dev.ravi.spring_1.model.BookModel;
import dev.ravi.spring_1.model.BookTitle;
import dev.ravi.spring_1.utilities.BookComparator;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class BookRepository {
    List<BookModel> bookList = new ArrayList<>();

    public BookRepository(){
        createTestBookList();
    }

    private void createTestBookList(){
        BookModel book1 = new BookModel(1L, "A Revolução dos Bichos", 1945);
        BookModel book2 = new BookModel(2L, "Diário de Anne Frank", 1947);
        BookModel book3 = new BookModel(3L, "A Metamorfose", 1915);
        bookList.add(book1);
        bookList.add(book2);
        bookList.add(book3);
    }

    public List<BookModel> findAllBooks(){
        return this.bookList;
    }

    public BookModel findById(Long id){
        return bookList.stream().filter(book -> book.getId().equals(id)).findFirst().get();
    }

    public BookModel createBook(BookModel newBook){
        newBook.setId(bookList.getLast().getId() + 1);
        bookList.add(newBook);
        return newBook;
    }

    public BookModel updateBook(BookModel toUpdate) {
        BookModel previousVersion = bookList
                .stream()
                .filter(book -> book.getId().equals(toUpdate.getId()))
                .findFirst()
                .get();

        bookList.remove(previousVersion);
        bookList.add(toUpdate);

        bookList.sort(new BookComparator());
        
        return toUpdate;
    }

	public BookModel updateBookTitle(Long id, String title) {
        BookModel toUpdate = bookList
                .stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .get();

        toUpdate.setTitle(title);

        return toUpdate;
	}

    public void deleteBook(Long id) {
        BookModel toDelete = bookList
                .stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .get();
                
        bookList.remove(toDelete);
    }
}

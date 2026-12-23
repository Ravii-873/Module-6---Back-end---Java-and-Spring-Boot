package dev.ravi.spring_1.service;

import dev.ravi.spring_1.model.BookModel;
import dev.ravi.spring_1.model.BookTitle;

import java.util.List;
import dev.ravi.spring_1.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository = new BookRepository();

    public List<BookModel> findAllBooks(){
        return this.bookRepository.findAllBooks();
    }

    public BookModel findById(Long id){
        return this.bookRepository.findById(id);
    }

    public BookModel createBook(BookModel newBook){
        return this.bookRepository.createBook(newBook);
    }

    public BookModel updateBook(BookModel toUpdate) {
        return this.bookRepository.updateBook(toUpdate);
    }

    public BookModel updateBookTitle(Long id, BookTitle bookTitle) {
        return this.bookRepository.updateBookTitle(id, bookTitle.getTitle());
    }

    public void deleteBook(Long id) {
        this.bookRepository.deleteBook(id);
    }
}

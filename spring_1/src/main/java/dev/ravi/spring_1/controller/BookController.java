package dev.ravi.spring_1.controller;

import dev.ravi.spring_1.model.BookModel;
import dev.ravi.spring_1.model.BookTitle;
import dev.ravi.spring_1.service.BookService;

import java.net.URI;
import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;
    
    @GetMapping
    public ResponseEntity<List<BookModel>> findAllBooks() {
        List<BookModel> list = this.bookService.findAllBooks();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookModel> findById(@PathVariable("id") Long id){
        BookModel foundBook = this.bookService.findById(id);
        return ResponseEntity.ok(foundBook);
    }

    @PostMapping
    public ResponseEntity<BookModel> createBook(
        @RequestBody BookModel newBook, 
        UriComponentsBuilder uriCompBuild
    ) {
        BookModel returnBook = this.bookService.createBook(newBook);
        URI uri = uriCompBuild
                .path("/books/{id}")
                .buildAndExpand(returnBook.getId())
                .toUri();
        return ResponseEntity.created(uri).body(returnBook);
    }

    @PutMapping
    public ResponseEntity<BookModel> updateBook(@RequestBody BookModel toUpdate) {
        BookModel updatedBook = this.bookService.updateBook(toUpdate);
        return ResponseEntity.ok(updatedBook);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BookModel> updateBookTitle(
        @PathVariable Long id, 
        @RequestBody BookTitle bookTitle
    ) {
        BookModel updatedBook = this.bookService.updateBookTitle(id, bookTitle);
        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteBook(@PathVariable("id") Long id){
        this.bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}

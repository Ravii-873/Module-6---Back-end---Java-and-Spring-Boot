package dev.ravi.spring_1.controller;

import dev.ravi.spring_1.model.BookModel;
import java.util.List;
import dev.ravi.spring_1.service.BookService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;
    
    @GetMapping
    public List<BookModel> findAllBooks() {
        return this.bookService.findAllBooks();
    }

    @GetMapping("/{id}")
    public BookModel findById(@PathVariable("id") Long id){
        return this.bookService.findById(id);
    }
}

package br.ifsul.work.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.ifsul.work.domain.Book;

@RestController
@RequestMapping("/api/books")
public class ApiController {

	@GetMapping
    public List<Book> list() {
        return BookController.books;
    }

    @GetMapping("/{id}")
    public Book findById(@PathVariable Integer id) {

        return BookController.books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Book insert(@RequestBody Book book) {

        book.setId(BookController.books.size() + 1);

        BookController.books.add(book);

        return book;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {

        BookController.books.removeIf(book -> book.getId() == id);
	
    }};

package pl.coderslab;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/books")
public class BookController {

    MockBookService mockBookService = new MockBookService();

    public BookController(MockBookService mockBookService) {
        this.mockBookService = mockBookService;
    }

    @RequestMapping("")
    public List<Book> getBooks() {
        return mockBookService.getBooks();
    }

    @RequestMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        return mockBookService.getBook(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Book not found"
        ));
    }

    @PostMapping("")
    public String addBook(@RequestBody Book book) {
        mockBookService.addBook(book);
        return "Book " + book.getTitle() + " was added";
    }

    @PutMapping("")
    public String updateBook(@RequestBody Book book) {
        mockBookService.updateBook(book);
        return "Book " + book.getTitle() + " was updated";
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        mockBookService.deleteBook(id);
        return "Book with id " + id + " was deleted";
    }

    @RequestMapping("/helloBook")
    public Book helloBook() {
        return new Book(1L, "9788324631766", "Thinking in Java",
                "Bruce Eckel", "Helion", "programming");
    }
}

package pl.coderslab;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Component
public class MockBookService implements BookService {

    private List<Book> list;
    private static Long nextId = 4L;

    public MockBookService() {
        list = new ArrayList<>();
        list.add(new Book(1L, "9788324631766", "Thinking in Java", "Bruce	Eckel", "Helion", "programming"));
        list.add(new Book(2L, "9788324627738", "Rusz	glowa	Java.", "Sierra	Kathy,	Bates	Bert", "Helion",
                "programming"));
        list.add(new Book(3L, "9780130819338", "Java	2.	Podstawy", "Cay	Horstmann,	Gary	Cornell", "Helion",
                "programming"));
    }

    @Override
    public List<Book> getBooks() {
        return list;
    }

    @Override
    public Optional<Book> getBook(Long id) {
        return list.stream()
                .filter(book -> Objects.equals(book.getId(), id))
                .findFirst();
    }

    @Override
    public void addBook(@RequestBody Book book) {
        Book newBook = new Book(nextId, book.getIsbn(), book.getTitle(), book.getAuthor(), book.getPublisher(), book.getType());
        list.add(newBook);
        nextId++;
    }

    @Override
    public void updateBook(Book book) {
        getBook(book.getId()).ifPresent(existing -> {
            existing.setTitle(book.getTitle());
            existing.setAuthor(book.getAuthor());
            existing.setIsbn(book.getIsbn());
            existing.setPublisher(book.getPublisher());
            existing.setType(book.getType());
        });
    }

    @Override
    public void deleteBook(Long id) {
        list.removeIf(book -> Objects.equals(book.getId(), id));
    }
}

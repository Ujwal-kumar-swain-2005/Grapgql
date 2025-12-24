package books.api;

import books.book.Book;
import books.book.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookRestController {

    private static final Logger log = LoggerFactory.getLogger(BookRestController.class);
    private final BookRepository bookRepository;

    public BookRestController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping("/")
    public List<Book> books() {
        return bookRepository.findAll();
    }





    @GetMapping(path = "/", version = "1.0")
    public List<Book> booksV1() {
        log.info("Getting all books using version {}", "1.0");
        return bookRepository.findAll();
    }

    @GetMapping(path = "/", version = "1.2+")
    public List<Book> booksV12() {
        log.info("Getting all books using version {}", "1.2+");
        return bookRepository.findAll();
    }

    @GetMapping(path = "/", version = "2.0")
    public ResponseEntity<List<Book>> booksV2() {
        log.info("Getting all books using version {}", "2.0");
        return ResponseEntity.ok(bookRepository.findAll());
    }

}

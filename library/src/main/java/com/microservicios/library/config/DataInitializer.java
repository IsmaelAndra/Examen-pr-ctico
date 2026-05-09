package com.microservicios.library.config;

import com.microservicios.library.entity.Book;
import com.microservicios.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final BookRepository bookRepository;

    public DataInitializer(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (bookRepository.count() > 0) return;

        List<Book> books = List.of(
                new Book(null, "Clean Code", "Robert C. Martin", "9780132350884", LocalDate.of(2008, 8, 1), "Programming", true),
                new Book(null, "The Pragmatic Programmer", "David Thomas", "9780201616224", LocalDate.of(1999, 10, 1), "Programming", true),
                new Book(null, "Design Patterns", "Erich Gamma", "9780201633610", LocalDate.of(1994, 10, 1), "Programming", true),
                new Book(null, "Refactoring", "Martin Fowler", "9780201485677", LocalDate.of(1999, 7, 1), "Programming", true),
                new Book(null, "Introduction to Algorithms", "Thomas H. Cormen", "9780262033848", LocalDate.of(2009, 7, 1), "Computer Science", true),
                new Book(null, "Structure and Interpretation", "Harold Abelson", "9780262510875", LocalDate.of(1984, 7, 1), "Computer Science", true),
                new Book(null, "The Art of Computer Programming", "Donald Knuth", "9780201896831", LocalDate.of(1968, 1, 1), "Computer Science", true),
                new Book(null, "Code Complete", "Steve McConnell", "9780735619678", LocalDate.of(2004, 6, 1), "Programming", true),
                new Book(null, "Don't Make Me Think", "Steve Krug", "9780321965516", LocalDate.of(2000, 1, 1), "UX Design", true),
                new Book(null, "The Mythical Man-Month", "Fred Brooks", "9780201835953", LocalDate.of(1975, 1, 1), "Software Engineering", true),
                new Book(null, "Peopleware", "Tom DeMarco", "9780932633439", LocalDate.of(1987, 1, 1), "Software Engineering", true),
                new Book(null, "Domain-Driven Design", "Eric Evans", "9780321125217", LocalDate.of(2003, 8, 1), "Architecture", true),
                new Book(null, "Clean Architecture", "Robert C. Martin", "9780134494166", LocalDate.of(2017, 9, 1), "Architecture", true),
                new Book(null, "Head First Design Patterns", "Eric Freeman", "9780596007126", LocalDate.of(2004, 10, 1), "Programming", true),
                new Book(null, "Java Concurrency in Practice", "Brian Goetz", "9780321349606", LocalDate.of(2006, 5, 1), "Java", true),
                new Book(null, "Effective Java", "Joshua Bloch", "9780134685991", LocalDate.of(2018, 1, 1), "Java", true),
                new Book(null, "Spring in Action", "Craig Walls", "9781617294945", LocalDate.of(2018, 10, 1), "Java", true),
                new Book(null, "Microservices Patterns", "Chris Richardson", "9781617294549", LocalDate.of(2018, 11, 1), "Architecture", true),
                new Book(null, "Building Microservices", "Sam Newman", "9781492034025", LocalDate.of(2021, 1, 1), "Architecture", true),
                new Book(null, "The Go Programming Language", "Alan Donovan", "9780134190440", LocalDate.of(2015, 10, 1), "Programming", false)
        );
        bookRepository.saveAll(books);
        System.out.println("--- 20 libros insertados en library_db ---");
    }
}

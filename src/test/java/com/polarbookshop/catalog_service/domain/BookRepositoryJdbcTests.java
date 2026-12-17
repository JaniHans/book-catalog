package com.polarbookshop.catalog_service.domain;
import com.polarbookshop.catalog_service.config.DataConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jdbc.test.autoconfigure.DataJdbcTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.data.jdbc.core.JdbcAggregateTemplate;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJdbcTest // identifies a test class that focuses on spring data jdbc components
@Import(DataConfig.class) // imports data configuration needed to enable auditing
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE // disables the default embedded test database
)
@ActiveProfiles("integration")
public class BookRepositoryJdbcTests {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private JdbcAggregateTemplate jdbcAggregateTemplate; // lower level object to interact with the database

    @Test
    void findBookByIsbnWhenExisting() {
        String bookIsbn = "1234561237";
        Book book = Book.of(bookIsbn, "Title", "Author", 12.90, "Publisher");
        jdbcAggregateTemplate.insert(book);

        Optional<Book> actualBook = bookRepository.findByIsbn(bookIsbn);

       assertThat(actualBook.isPresent());
       assertThat(actualBook.get().isbn()).isEqualTo(book.isbn());
    }
}

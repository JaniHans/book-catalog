package com.polarbookshop.catalog_service.web;

import com.polarbookshop.catalog_service.domain.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
public class BookJsonTests {

    @Autowired
    private JacksonTester<Book> json;

    @Test
    void testSerialize() throws Exception {

        Instant now = Instant.now();

        Book book = new Book("1", "1234567890", "Title", "Author", 9.90, "Publisher", now, now, 1);
        var jsonContent = json.write(book);

        assertThat(jsonContent).extractingJsonPathStringValue("@.id")
                .isEqualTo(book.id());
        assertThat(jsonContent).extractingJsonPathStringValue("@.isbn")
                .isEqualTo(book.isbn());
        assertThat(jsonContent).extractingJsonPathStringValue("@.title")
                .isEqualTo(book.title());
        assertThat(jsonContent).extractingJsonPathStringValue("@.author")
                .isEqualTo(book.author());
        assertThat(jsonContent).extractingJsonPathNumberValue("@.price")
                .isEqualTo(book.price());
        assertThat(jsonContent).extractingJsonPathStringValue("@.createdDate")
                .isEqualTo(book.createdDate().toString());
        assertThat(jsonContent).extractingJsonPathNumberValue("@.version")
                .isEqualTo(book.version());

    }

    @Test
    void testDeserialize() throws Exception {
        var createdDate = "2026-12-15T10:15:30Z";
        var lastModifiedDate = "2026-12-15T12:45:00.123Z";

        var content = """
                {
                "id": "1",
                "isbn": "1234567890",
                "title": "Title",
                "author": "Author",
                "price": 9.90,
                "publisher": "Publisher",
                "createdDate": "%s",
                "lastModifiedDate": "%s",
                "version": 0
                }
                """.formatted(createdDate, lastModifiedDate);
        assertThat(json.parse(content))
                .usingRecursiveComparison()
                .isEqualTo(new Book(
                        "1",
                        "1234567890",
                        "Title",
                        "Author",
                        9.90,
                        "Publisher",
                        Instant.parse(createdDate),
                        Instant.parse(lastModifiedDate),
                        0));
    }
}

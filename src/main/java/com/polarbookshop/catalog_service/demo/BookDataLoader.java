package com.polarbookshop.catalog_service.demo;

import com.polarbookshop.catalog_service.domain.Book;
import com.polarbookshop.catalog_service.domain.BookRepository;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("testdata")
public class BookDataLoader {

    private final BookRepository bookRepository;

    public BookDataLoader(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @EventListener(ApplicationReadyEvent.class) // test data generation triggered when an app startup phase is completed hence the class name
    public void loadBookTestData() {
        bookRepository.deleteAll();
        Book book1 = Book.of( "12234567891", "Northern Lights",
                "Lyra Silvester", 9.90, "OReily");
        Book book2 = Book.of( "12234567892", "Polar Journey",
                "Iorek Polarson", 12.90, "Manning");
        bookRepository.saveAll(List.of(book1, book2));
    }
}

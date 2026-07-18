package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
//import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api")
public class LibraryController {

    private final LibraryDatabaseService dbService = new LibraryDatabaseService();

    @GetMapping("/books")
    public List<Book> getBooks() {
        return dbService.getAllBooks();
    }

    @GetMapping("/members")
    public List<Member> getMembers() {
        return dbService.getAllMembers();
    }

    @GetMapping("/health")
    public String health() {
        return "✅ REST API работает!";
    }

}
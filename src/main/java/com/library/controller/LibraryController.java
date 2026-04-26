package com.library.controller;

import com.library.model.Book;
import com.library.model.Member;
import com.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LibraryController {

    @Autowired
    private LibraryService service;

    // ── Stats ──────────────────────────────────────────────────────────────
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> stats() {
        return ResponseEntity.ok(Map.of(
            "totalBooks",     service.totalBooks(),
            "availableBooks", service.availableBooks(),
            "borrowedBooks",  service.borrowedBooks(),
            "totalMembers",   service.totalMembers()
        ));
    }

    // ── Books ──────────────────────────────────────────────────────────────
    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }

    @GetMapping("/books/search")
    public List<Book> searchBooks(@RequestParam String q) {
        return service.searchBooks(q);
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBook(@PathVariable String id) {
        return service.getBook(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/books")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        return ResponseEntity.ok(service.addBook(book));
    }

    @PutMapping("/books/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable String id, @RequestBody Book book) {
        return service.updateBook(id, book)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<Map<String, String>> deleteBook(@PathVariable String id) {
        if (service.deleteBook(id)) {
            return ResponseEntity.ok(Map.of("message", "Book deleted"));
        }
        return ResponseEntity.notFound().build();
    }

    // ── Members ────────────────────────────────────────────────────────────
    @GetMapping("/members")
    public List<Member> getAllMembers() {
        return service.getAllMembers();
    }

    @GetMapping("/members/{id}")
    public ResponseEntity<Member> getMember(@PathVariable String id) {
        return service.getMember(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/members")
    public ResponseEntity<Member> addMember(@RequestBody Member member) {
        return ResponseEntity.ok(service.addMember(member));
    }

    @DeleteMapping("/members/{id}")
    public ResponseEntity<Map<String, String>> deleteMember(@PathVariable String id) {
        if (service.deleteMember(id)) {
            return ResponseEntity.ok(Map.of("message", "Member deleted"));
        }
        return ResponseEntity.notFound().build();
    }

    // ── Borrow / Return ────────────────────────────────────────────────────
    @PostMapping("/borrow")
    public ResponseEntity<Map<String, String>> borrowBook(@RequestBody Map<String, String> body) {
        String result = service.borrowBook(body.get("bookId"), body.get("memberId"));
        if ("Success".equals(result)) {
            return ResponseEntity.ok(Map.of("message", "Book borrowed successfully!"));
        }
        return ResponseEntity.badRequest().body(Map.of("error", result));
    }

    @PostMapping("/return")
    public ResponseEntity<Map<String, String>> returnBook(@RequestBody Map<String, String> body) {
        String result = service.returnBook(body.get("bookId"), body.get("memberId"));
        if ("Success".equals(result)) {
            return ResponseEntity.ok(Map.of("message", "Book returned successfully!"));
        }
        return ResponseEntity.badRequest().body(Map.of("error", result));
    }
}

package com.library.repository;

import com.library.model.Book;
import com.library.model.Member;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class LibraryRepository {

    // In-memory storage (no database needed for basic system)
    private final Map<String, Book> books = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();

    public LibraryRepository() {
        // Seed with some sample books
        addBook(new Book("B001", "The Great Gatsby", "F. Scott Fitzgerald", "Fiction", 1925, true, null));
        addBook(new Book("B002", "To Kill a Mockingbird", "Harper Lee", "Fiction", 1960, true, null));
        addBook(new Book("B003", "1984", "George Orwell", "Dystopian", 1949, true, null));
        addBook(new Book("B004", "Clean Code", "Robert C. Martin", "Technology", 2008, true, null));
        addBook(new Book("B005", "Dune", "Frank Herbert", "Sci-Fi", 1965, true, null));
        addBook(new Book("B006", "Atomic Habits", "James Clear", "Self-Help", 2018, true, null));

        // Seed with sample members
        addMember(new Member("M001", "Alice Johnson", "alice@email.com", new ArrayList<>()));
        addMember(new Member("M002", "Bob Smith", "bob@email.com", new ArrayList<>()));
    }

    // ── Books ──────────────────────────────────────────────────────────────
    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public Optional<Book> getBookById(String id) {
        return Optional.ofNullable(books.get(id));
    }

    public Book addBook(Book book) {
        if (book.getId() == null || book.getId().isBlank()) {
            book.setId("B" + String.format("%03d", books.size() + 1));
        }
        book.setAvailable(true);
        books.put(book.getId(), book);
        return book;
    }

    public Optional<Book> updateBook(String id, Book updated) {
        if (!books.containsKey(id)) return Optional.empty();
        updated.setId(id);
        books.put(id, updated);
        return Optional.of(updated);
    }

    public boolean deleteBook(String id) {
        return books.remove(id) != null;
    }

    // ── Members ────────────────────────────────────────────────────────────
    public List<Member> getAllMembers() {
        return new ArrayList<>(members.values());
    }

    public Optional<Member> getMemberById(String id) {
        return Optional.ofNullable(members.get(id));
    }

    public Member addMember(Member member) {
        if (member.getId() == null || member.getId().isBlank()) {
            member.setId("M" + String.format("%03d", members.size() + 1));
        }
        if (member.getBorrowedBookIds() == null) {
            member.setBorrowedBookIds(new ArrayList<>());
        }
        members.put(member.getId(), member);
        return member;
    }

    public boolean deleteMember(String id) {
        return members.remove(id) != null;
    }
}

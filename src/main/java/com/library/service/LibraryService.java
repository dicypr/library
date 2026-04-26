package com.library.service;

import com.library.model.Book;
import com.library.model.Member;
import com.library.repository.LibraryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibraryService {

    @Autowired
    private LibraryRepository repo;

    // ── Books ──────────────────────────────────────────────────────────────
    public List<Book> getAllBooks() {
        return repo.getAllBooks();
    }

    public Optional<Book> getBook(String id) {
        return repo.getBookById(id);
    }

    public Book addBook(Book book) {
        return repo.addBook(book);
    }

    public Optional<Book> updateBook(String id, Book book) {
        return repo.updateBook(id, book);
    }

    public boolean deleteBook(String id) {
        return repo.deleteBook(id);
    }

    public List<Book> searchBooks(String query) {
        String q = query.toLowerCase();
        return repo.getAllBooks().stream()
            .filter(b -> b.getTitle().toLowerCase().contains(q)
                      || b.getAuthor().toLowerCase().contains(q)
                      || b.getGenre().toLowerCase().contains(q))
            .toList();
    }

    // ── Members ────────────────────────────────────────────────────────────
    public List<Member> getAllMembers() {
        return repo.getAllMembers();
    }

    public Optional<Member> getMember(String id) {
        return repo.getMemberById(id);
    }

    public Member addMember(Member member) {
        return repo.addMember(member);
    }

    public boolean deleteMember(String id) {
        return repo.deleteMember(id);
    }

    // ── Borrow / Return ────────────────────────────────────────────────────
    public String borrowBook(String bookId, String memberId) {
        Optional<Book> bookOpt = repo.getBookById(bookId);
        Optional<Member> memberOpt = repo.getMemberById(memberId);

        if (bookOpt.isEmpty()) return "Book not found.";
        if (memberOpt.isEmpty()) return "Member not found.";

        Book book = bookOpt.get();
        Member member = memberOpt.get();

        if (!book.isAvailable()) {
            return "Book is already borrowed by " + book.getBorrowedBy() + ".";
        }
        if (member.getBorrowedBookIds().size() >= 3) {
            return "Member has reached the borrowing limit (3 books max).";
        }

        book.setAvailable(false);
        book.setBorrowedBy(member.getName());
        member.getBorrowedBookIds().add(bookId);

        return "Success";
    }

    public String returnBook(String bookId, String memberId) {
        Optional<Book> bookOpt = repo.getBookById(bookId);
        Optional<Member> memberOpt = repo.getMemberById(memberId);

        if (bookOpt.isEmpty()) return "Book not found.";
        if (memberOpt.isEmpty()) return "Member not found.";

        Book book = bookOpt.get();
        Member member = memberOpt.get();

        if (book.isAvailable()) return "Book is not currently borrowed.";
        if (!member.getBorrowedBookIds().contains(bookId)) {
            return "This member did not borrow this book.";
        }

        book.setAvailable(true);
        book.setBorrowedBy(null);
        member.getBorrowedBookIds().remove(bookId);

        return "Success";
    }

    // ── Stats ──────────────────────────────────────────────────────────────
    public long totalBooks()     { return repo.getAllBooks().size(); }
    public long availableBooks() { return repo.getAllBooks().stream().filter(Book::isAvailable).count(); }
    public long borrowedBooks()  { return repo.getAllBooks().stream().filter(b -> !b.isAvailable()).count(); }
    public long totalMembers()   { return repo.getAllMembers().size(); }
}

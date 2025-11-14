package com.example.demo;

import com.example.demo.Book;
import com.example.demo.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LibraryService {

    private final BookRepository repo;

    public LibraryService(BookRepository repo) {
        this.repo = repo;
    }

    public List<Book> getAllBooks() { return repo.findAll(); }

    public Book addBook(Book book) { return repo.save(book); }

    public boolean deleteBook(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}

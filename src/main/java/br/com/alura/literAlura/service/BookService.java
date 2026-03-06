package br.com.alura.literAlura.service;

import br.com.alura.literAlura.model.Book;
import br.com.alura.literAlura.repositoy.BookRepository;
import org.springframework.stereotype.Service;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public DoubleSummaryStatistics getDownloadCountStatistics() {
        List<Book> books = repository.findAll();

        return books.stream()
                .filter(b -> b.getDownloadCount() != null)
                .collect(Collectors.summarizingDouble(Book::getDownloadCount));
    }
}
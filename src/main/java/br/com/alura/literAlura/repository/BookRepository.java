package br.com.alura.literAlura.repositoy;

import br.com.alura.literAlura.model.Author;
import br.com.alura.literAlura.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsByTitleIgnoreCase(String title);

    @Query("SELECT DISTINCT a FROM Author a")
    List<Author> listRegisteredAuthors();

    @Query("SELECT a FROM Author a WHERE a.birthYear <= :year AND (a.deathYear IS NULL OR a.deathYear >= :year)")
    List<Author> listLivingAuthorsInYear(@Param("year") int year);

    @Query("SELECT b FROM Book b WHERE b.language = :language")
    List<Book> listBooksInLanguage(@Param("language") String language);

    List<Book> findTop10ByOrderByDownloadCountDesc();

    @Query("SELECT a FROM Author a WHERE a.name ILIKE %:name%")
    List<Author> findAuthorsByNameContaining(@Param("name") String name);
}
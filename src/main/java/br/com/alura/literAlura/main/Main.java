package br.com.alura.literAlura.main;

import br.com.alura.literAlura.model.Author;
import br.com.alura.literAlura.model.Book;
import br.com.alura.literAlura.model.DataBookRecord;
import br.com.alura.literAlura.model.ResultsData;
import br.com.alura.literAlura.repositoy.BookRepository;
import br.com.alura.literAlura.service.APIconsumption;
import br.com.alura.literAlura.service.BookService;
import br.com.alura.literAlura.service.ConvertData;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private Scanner scanner = new Scanner(System.in);
    private final APIconsumption apiConsumption = new APIconsumption();
    private ConvertData convertData = new ConvertData();
    private BookRepository repository;
    private final String baseUrlAdress = "https://gutendex.com/books/?search=";
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public Main(BookRepository repository) {
        this.repository = repository;
    }

    public void showMenu() {
        var option = -1;

        while(option != 0) {
            System.out.println("Escolha o número de sua opção:");
            System.out.println("1- buscar livro pelo título");
            System.out.println("2- listar livros registrados");
            System.out.println("3- listar autores registrados");
            System.out.println("4- listar autores vivos em um determinado ano");
            System.out.println("5- listar livros em um determinado idioma");
            System.out.println("6- Listar estatísticas de downloads de todos livros");
            System.out.println("7- Listar os Top 10 livros mais baixados");
            System.out.println("8- Buscar autor por nome");
            System.out.println("0 - sair");

            try {
                option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {
                    case 1 -> searchBookByTitle();
                    case 2 -> listRegisteredBooks();
                    case 3 -> listRegisteredAuthors();
                    case 4 -> {
                        System.out.println("Comece com um ano:");
                        int year = scanner.nextInt();
                        scanner.nextLine();
                        listLivingAuthorsInYear(year);
                    }
                    case 5 -> {
                        System.out.println("Introduzir a língua:");
                        System.out.println("Opções: pt (português), en (inglês), fr (francês), es (espanhol)");
                        String language = scanner.nextLine();
                        listBooksInLanguage(language);
                    }
                    case 6 -> printDownloadCountStatistics();
                    case 7 -> listTop10MostDownloadedBooks();
                    case 8 -> searchAuthorByName();
                    case 0 -> System.out.println("Saindo...");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
            }
        }
    }

    private ResultsData getBookByAPI(String title) {
        var url = baseUrlAdress + title.replace(" ", "%20");
        var json = apiConsumption.getData(url);
        return convertData.getData(json, ResultsData.class);
    }

    private void searchBookByTitle() {
        System.out.println("Digite o nome do livro: ");
        String title = scanner.nextLine();
        ResultsData resultsData = getBookByAPI(title);

        if (resultsData.results() != null && !resultsData.results().isEmpty()) {
            DataBookRecord bookRecord = resultsData.results().get(0);
            Book newBook = new Book(bookRecord);

            if (repository.existsByTitleIgnoreCase(newBook.getTitle())) {
                System.out.println("O livro '" + newBook.getTitle() + "' já está cadastrado.");
            } else {
                try {
                    repository.save(newBook);
                    System.out.println("Livro encontrado e salvo: " + newBook.getTitle());
                    System.out.println(newBook);
                } catch (Exception e) {
                    System.out.println("Erro ao salvar no banco: " + e.getMessage());
                }
            }
        } else {
            System.out.println("Livro não encontrado na API Gutendex.");
        }
    }

    private void listRegisteredBooks() {
        List<Book> books = repository.findAll();
        if(books.isEmpty()) {
            System.out.println("Não há livros registrados!");
        } else {
            books.forEach(System.out::println);
        }
    }

    private void listRegisteredAuthors() {
        List<Author> authors = repository.listRegisteredAuthors();
        if(authors.isEmpty()) {
            System.out.println("Não há autores registrados!");
        } else {
            authors.forEach(a -> System.out.println("Autor: " + a.getName()));
        }
    }

    private void listLivingAuthorsInYear(int year) {
        List<Author> authorsLiving = repository.listLivingAuthorsInYear(year);
        if(authorsLiving.isEmpty()) {
            System.out.println("Não foram encontrados autores vivos no ano " + year);
        } else {
            authorsLiving.forEach(System.out::println);
        }
    }

    private void listBooksInLanguage(String language) {
        List<Book> books = repository.listBooksInLanguage(language);
        if(books.isEmpty()) {
            System.out.println("Não há livros registrados no idioma: " + language);
        } else {
            books.forEach(System.out::println);
        }
    }

    public void printDownloadCountStatistics() {
        BookService bookService = new BookService(repository);
        DoubleSummaryStatistics stats = bookService.getDownloadCountStatistics();

        System.out.println("--- Estatísticas de Downloads ---");
        System.out.println("Total de livros: " + stats.getCount());
        System.out.println("Total de downloads: " + stats.getSum());
        System.out.println("Média: " + stats.getAverage());
        System.out.println("Mínimo: " + stats.getMin());
        System.out.println("Máximo: " + stats.getMax());
    }

    public void listTop10MostDownloadedBooks() {
        repository.findTop10ByOrderByDownloadCountDesc().forEach(System.out::println);
    }

    public void searchAuthorByName() {
        System.out.println("Digite o nome do autor: ");
        String name = scanner.nextLine();
        List<Author> authors = repository.findAuthorsByNameContaining(name);
        if (authors.isEmpty()) {
            System.out.println("Nenhum autor encontrado.");
        } else {
            authors.forEach(System.out::println);
        }
    }
}
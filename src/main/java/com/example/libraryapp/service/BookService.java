package com.example.libraryapp.service;

import com.example.libraryapp.domain.Book;
import com.example.libraryapp.domain.Category;
import com.example.libraryapp.dto.BookDto;
import com.example.libraryapp.repository.BookRepository;
import com.example.libraryapp.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    private final CategoryRepository categoryRepository;

    public BookService(BookRepository bookRepository, CategoryRepository categoryRepository) {
        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
    }

    // Service Method to save a book entity using the repository.
    public BookDto saveBook(BookDto bookDto) {
        Book book = convertDtoToEntity(bookDto);
        book = bookRepository.save(book);
        bookDto.setBookId(book.getId());
        return bookDto;
    }

    // Service method to save list of books in a transaction.
    // need to save the items in a transactional way using batch processing.
    @Transactional
    public List<BookDto> saveBooksInTransaction(List<BookDto> books) {
        List<Book> bookList = new ArrayList<>();
        for (BookDto bookDto : books) {
            Book book = convertDtoToEntity(bookDto);
            bookList.add(book);
        }

        // save in batches to reduce memory/transaction pressure
        List<Book> savedBooks = new ArrayList<>();
        final int BATCH_SIZE = 50;
        for (int i = 0; i < bookList.size(); i += BATCH_SIZE) {
            int end = Math.min(i + BATCH_SIZE, bookList.size());
            savedBooks.addAll(bookRepository.saveAll(bookList.subList(i, end)));
        }
        books.clear();
        for (Book book : savedBooks) {
            BookDto bookDto = convertEntityToDto(book);
            bookDto.setBookId(book.getId());
            books.add(bookDto);
        }
        return books;
    }

    /**
     * Service method to find all books and convert to DTOs.
     * @return
     */
    public List<BookDto> findAllBooks() {
        List<Book> books = bookRepository.findAll();
        List<BookDto> bookDtos = new ArrayList<>();
        for (Book book : books) {
            bookDtos.add(convertEntityToDto(book));
        }
        return bookDtos;
    }

    /**
     * Service method to find all books and convert to DTOs with pagination.
     * @param pageNumber
     * @param pageSize
     * @return
     *
     */
    public List<BookDto> findAllBooksPaginated(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Book> books = bookRepository.findAllPaginated(pageable);
        List<BookDto> bookDtos = new ArrayList<>();
        for (Book book : books) {
            bookDtos.add(convertEntityToDto(book));
        }
        return bookDtos;
    }


    /**
     * Service method to find book by id.
     * @param id
     * @return
     */
    public BookDto findBookById(Long id) {
        Book book = bookRepository.findById(id).get();
        return convertEntityToDto(book);
    }


    /**
     * Service method to find books by category id.
     * @param categoryId
     * @return
     */
    public List<BookDto> findBooksByCategoryId(Long categoryId) {
        Category category = categoryRepository.findById(categoryId).get();
        List<Book> books = bookRepository.findByCategory(category);
        List<BookDto> bookDtos = new ArrayList<>();
        for (Book book : books) {
            bookDtos.add(convertEntityToDto(book));
        }
        return bookDtos;
    }

    // Method to convert Book to BookDto .
    private BookDto convertEntityToDto(Book book) {
        BookDto bookDto = new BookDto();
        bookDto.setTitle(book.getTitle());
        bookDto.setAuthor(book.getAuthor());
        bookDto.setIsbn(book.getIsbn());
        bookDto.setPublicationYear(book.getYearPublished());
        bookDto.setPublisher(book.getPublisher());
        bookDto.setCategoryId(book.getCategory().getId());
        return bookDto;
    }

    private Book convertDtoToEntity(BookDto bookDTO) {
        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setAuthor(bookDTO.getAuthor());
        book.setIsbn(bookDTO.getIsbn());
        book.setYearPublished(bookDTO.getPublicationYear());
        book.setPublisher(bookDTO.getPublisher());

        Category category = categoryRepository.findById(bookDTO.getCategoryId()).get();

        book.setCategory(category);
        return book;
    }

    /**
     * Service method to update a book.
     * @param bookId
     * @param bookDto
     * @return
     */
    public BookDto updateBook(Long bookId, BookDto bookDto) {
        Book existingBook = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found"));
        existingBook.setTitle(bookDto.getTitle());
        existingBook.setAuthor(bookDto.getAuthor());
        existingBook.setIsbn(bookDto.getIsbn());
        existingBook.setYearPublished(bookDto.getPublicationYear());
        existingBook.setPublisher(bookDto.getPublisher());

        Category category = categoryRepository.findById(bookDto.getCategoryId()).get();
        existingBook.setCategory(category);
        bookRepository.save(existingBook);
        return bookDto;
    }

    /**
     * Service method to delete a book by id.
     * @param bookId
     */
    public void deleteBookById(Long bookId) {
        bookRepository.deleteById(bookId);
    }
}

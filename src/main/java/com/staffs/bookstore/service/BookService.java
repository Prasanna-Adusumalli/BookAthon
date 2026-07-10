package com.staffs.bookstore.service;

import com.staffs.bookstore.dto.BookDTO;
import com.staffs.bookstore.dto.NewBookDTO;

import java.util.List;

public interface BookService {
    List<BookDTO> getSummaryOfAllBooks();

    BookDTO getBookDetails(int bookId);

    List<BookDTO> getBookDetailsByTitle(String bookTitle);

    List<BookDTO> getBookDetailsByAuthor(String authorName);

    BookDTO addBookDetails(NewBookDTO newBook);

    boolean deleteBook(int id);

    BookDTO updateBookDetails(int id, int newPrice);
}

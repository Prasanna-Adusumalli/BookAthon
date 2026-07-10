package com.staffs.bookstore.service.impl;

import com.staffs.bookstore.dto.BookDTO;
import com.staffs.bookstore.dto.DTOFactory;
import com.staffs.bookstore.dto.NewBookDTO;
import com.staffs.bookstore.entity.Book;
import com.staffs.bookstore.repository.book.command.Command;
import com.staffs.bookstore.repository.book.command.CommandFactory;
import com.staffs.bookstore.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class BookServiceImpl implements BookService {
    private DTOFactory dtoFactory;
    @Autowired
    @Qualifier("bookCF")
    private final CommandFactory commandFactory;


    public List<BookDTO> getSummaryOfAllBooks() {
        List<BookDTO> bookDTOList = new ArrayList<>();
        List<Book> bookList = (List<Book>) commandFactory.create(Command.GET_BOOK_LIST).execute();
        for (Book b : bookList) {
            BookDTO bookDTO = dtoFactory.createBookDTO(b);
            bookDTOList.add(bookDTO);
        }
        return bookDTOList;
    }

    public BookDTO getBookDetails(int bookId) {
        Book book = (Book) commandFactory.create(Command.GET_BOOK_BY_ID, bookId).execute();
        if (book != null) {
            BookDTO bookDTO = dtoFactory.createBookDTO(book);
            return bookDTO;
        }
        return null;
    }

    public List<BookDTO> getBookDetailsByTitle(String bookTitle) {
        List<BookDTO> bookDTOList = new ArrayList<>();
        List<Book> bookList = (List<Book>) commandFactory.create(Command.GET_BOOK_BY_TITLE, bookTitle).execute();
        for (Book book : bookList) {
            BookDTO bookDTO = dtoFactory.createBookDTO(book);
            bookDTOList.add(bookDTO);
        }
        return bookDTOList;
    }

    public List<BookDTO> getBookDetailsByAuthor(String authorName) {
        List<BookDTO> bookDTOList = new ArrayList<>();
        List<Book> bookList = (List<Book>) commandFactory.create(Command.GET_BOOK_BY_AUTHOR, authorName).execute();
        for (Book book : bookList) {
            BookDTO bookDTO = dtoFactory.createBookDTO(book);
            bookDTOList.add(bookDTO);
        }
        return bookDTOList;
    }

    public BookDTO addBookDetails(NewBookDTO newBookDTO) {
        return dtoFactory.createBookDTO((Book) commandFactory.create(Command.ADD_BOOK, newBookDTO).execute());
    }

    public boolean deleteBook(int id) {
        return (boolean) commandFactory.create(Command.DELETE_BOOK, id).execute();
    }

    public BookDTO updateBookDetails(int id, int newPrice) {
        return dtoFactory.createBookDTO((Book) commandFactory.create(Command.UPDATE_PRICE, id, newPrice).execute());
    }
}

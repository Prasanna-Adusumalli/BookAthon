package com.staffs.bookstore.repository.book.command;

import com.staffs.bookstore.dto.NewBookDTO;
import com.staffs.bookstore.entity.EntityFactory;
import com.staffs.bookstore.repository.author.AuthorRepository;
import com.staffs.bookstore.repository.book.BookRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import static com.staffs.bookstore.repository.book.command.Command.*;

@Component("bookCF")
@AllArgsConstructor
public class CommandFactory {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final EntityFactory entityFactory;

    public Command create(int commandCode, Object... params) {
        switch (commandCode) {
            case GET_BOOK_LIST:
                return new GetBookListCommand(bookRepository);
            case GET_BOOK_BY_ID:
                return new GetBookByIdCommand(bookRepository, (Integer) params[0]);
            case GET_BOOK_BY_TITLE:
                return new GetBooksByTitleCommand(bookRepository, (String) params[0]);
            case GET_BOOK_BY_AUTHOR:
                return new GetBooksByAuthorCommand(bookRepository, authorRepository, (String) params[0]);
            case ADD_BOOK:
                return new AddBookCommand(bookRepository, authorRepository, entityFactory, (NewBookDTO) params[0]);
            case DELETE_BOOK:
                return new DeleteBookCommand(bookRepository, (Integer) params[0]);
            case UPDATE_PRICE:
                return new UpdateBookPrice(bookRepository, (Integer) params[0], (Integer) params[1]);
            default:
                return null;
        }
    }
}

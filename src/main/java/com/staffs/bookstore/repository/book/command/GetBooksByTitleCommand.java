package com.staffs.bookstore.repository.book.command;

import com.staffs.bookstore.repository.book.BookRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetBooksByTitleCommand implements Command {
    private final BookRepository bookRepository;
    private final String bookTitle;

    @Override
    public Object execute() {
        return bookRepository.findBooksByTitleIgnoreCase(bookTitle);
    }
}

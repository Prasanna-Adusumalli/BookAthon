package com.staffs.bookstore.repository.book.command;

import com.staffs.bookstore.repository.book.BookRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetBookByIdCommand implements Command {
    private final BookRepository bookRepository;
    private final int bookId;

    @Override
    public Object execute() {
        return bookRepository
                .findById(bookId).orElse(null);
    }
}

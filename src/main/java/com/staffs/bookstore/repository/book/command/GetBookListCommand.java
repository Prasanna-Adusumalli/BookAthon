package com.staffs.bookstore.repository.book.command;

import com.staffs.bookstore.entity.Book;
import com.staffs.bookstore.repository.book.BookRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetBookListCommand implements Command {
    private final BookRepository bookRepository;

    @Override
    public List<Book> execute() {
        return bookRepository.findAll();
    }
}

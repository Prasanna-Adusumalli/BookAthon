package com.staffs.bookstore.repository.book.command;

import com.staffs.bookstore.repository.author.AuthorRepository;
import com.staffs.bookstore.repository.book.BookRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetBooksByAuthorCommand implements Command {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final String authorName;

    @Override
    public Object execute() {
        return bookRepository.findBooksByAuthor
                (authorRepository.findAuthorByAuthorNameIgnoreCase(authorName).
                        orElse(null));
    }
}

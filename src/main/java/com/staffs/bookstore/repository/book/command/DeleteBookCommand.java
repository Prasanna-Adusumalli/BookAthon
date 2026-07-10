package com.staffs.bookstore.repository.book.command;

import com.staffs.bookstore.repository.book.BookRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteBookCommand implements Command {
    private final BookRepository bookRepository;
    private final int id;

    @Override
    public Boolean execute() {
        if (bookRepository.existsById(id)) {
            try {
                bookRepository.deleteById(id);
                return true;
            } catch (Exception e) {
                e.printStackTrace(System.err);
                return false;
            }
        }
        return false;
    }
}

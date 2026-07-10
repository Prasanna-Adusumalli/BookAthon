package com.staffs.bookstore.repository.book.command;

import com.staffs.bookstore.entity.Book;
import com.staffs.bookstore.repository.book.BookRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UpdateBookPrice implements Command {
    private final BookRepository bookRepository;
    private final int id;
    private final int newPrice;

    @Override
    public Object execute() {
        if (bookRepository.existsById(id)) {
            Book existingBook = bookRepository.findById(id).get();
            existingBook.setPrice(newPrice);
            return bookRepository.save(existingBook);
        }
        return null;
    }
}

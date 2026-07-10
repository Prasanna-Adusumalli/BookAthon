package com.staffs.bookstore.repository.book.command;

import com.staffs.bookstore.dto.NewBookDTO;
import com.staffs.bookstore.entity.Author;
import com.staffs.bookstore.entity.Book;
import com.staffs.bookstore.entity.EntityFactory;
import com.staffs.bookstore.repository.author.AuthorRepository;
import com.staffs.bookstore.repository.book.BookRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AddBookCommand implements Command {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final EntityFactory entityFactory;
    private final NewBookDTO newBookDTO;

    @Override
    public Object execute() {
        Book addedBook = entityFactory.create(newBookDTO);
        Author existingAuthor = authorRepository.findAuthorByAuthorNameIgnoreCase(newBookDTO.getAuthorName()).orElse(null);
        //To check if book already exists search with combination of Title and Author
        Book existingBook = bookRepository.findBookByTitleAndAuthor
                (addedBook.getTitle(), existingAuthor);
        //If book already exists, increase the quantity of the book
        if (existingBook != null) {
            int presentCount = existingBook.getQuantity();
            existingBook.setQuantity(presentCount + addedBook.getQuantity());
            return bookRepository.save(existingBook);
        }
        //If book does not exist add new book
        if (existingAuthor != null) {
            addedBook.setAuthor(existingAuthor);
        } else {
            Author newAuthor = authorRepository.save(addedBook.getAuthor());
            addedBook.setAuthor(newAuthor);
        }
        return bookRepository.save(addedBook);
    }
}

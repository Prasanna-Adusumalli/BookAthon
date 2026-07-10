package com.staffs.bookstore.controller;

import com.staffs.bookstore.dto.BookDTO;
import com.staffs.bookstore.dto.NewBookDTO;
import com.staffs.bookstore.service.BookService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/book")
@AllArgsConstructor
@Validated
public class BookRestController {
    @Autowired
    private final BookService bookService;

    @GetMapping(path = "all")
    public List<BookDTO> getSummaryOfAllBooks() {
        return bookService.getSummaryOfAllBooks();
    }

    @GetMapping(path = "id/{id}")
    public BookDTO getBookDetails(@PathVariable("id")
                                  @Min(value = 1, message = "Book Id must be greater than zero") int bookId) {
        BookDTO bookDTO = bookService.getBookDetails(bookId);
        return bookDTO;
    }

    @GetMapping(path = "title/{title}")
    public List<BookDTO> getBookDetailsByTitle(@PathVariable("title")
                                               @NotBlank(message = "Book Title cannot be blank") String bookTitle) {
        List<BookDTO> bookDTOList = bookService.getBookDetailsByTitle(bookTitle);
        return bookDTOList;
    }

    @GetMapping(path = "name/{authorName}")
    public List<BookDTO> getBookDetailsByAuthor(@PathVariable("authorName")
                                                @NotBlank(message = "Author name cannot be blank") String authorName) {
        List<BookDTO> bookDTOList = bookService.getBookDetailsByAuthor(authorName);
        return bookDTOList;
    }

    @PostMapping(path = "add")
    public BookDTO addBook(@RequestBody NewBookDTO bookDTO) {
        return bookService.addBookDetails(bookDTO);
    }

    @DeleteMapping(path = "delete/{id}")
    public boolean deleteBook(@PathVariable() int id) {
        return bookService.deleteBook(id);
    }

    @PutMapping(path = "updateBook/{id}")
    public BookDTO updateBookPrice(@PathVariable(name = "id")
                                   @Min(value = 1, message = "Id must be greater than zero") int id,
                                   @RequestParam(name = "price") int price) {
        return bookService.updateBookDetails(id, price);
    }
}

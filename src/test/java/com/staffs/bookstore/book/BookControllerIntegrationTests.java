package com.staffs.bookstore.book;

import com.staffs.bookstore.entity.Author;
import com.staffs.bookstore.entity.Book;
import com.staffs.bookstore.repository.author.AuthorRepository;
import com.staffs.bookstore.repository.book.BookRepository;
import com.staffs.bookstore.repository.orderdetail.OrderDetailRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class BookControllerIntegrationTests {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    @Test
    public void whenBookExistsAndReturnById() throws Exception {
        orderDetailRepository.deleteAll();
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        Author author = new Author(0, "Paul Coelho");
        Author newAuthor = authorRepository.save(author);
        Book book = new Book(0, "Secret", newAuthor, 30, 10);
        Book newBook = bookRepository.save(book);

        mockMvc
                .perform(get("/book/id/" + newBook.getId()))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.title").value("Secret"))
                .andExpect(jsonPath("$.authorName").value("Paul Coelho"));
    }

    @Test
    public void whenBookExistsAndReturnByTitle() throws Exception {
        orderDetailRepository.deleteAll();
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        Author author = new Author(0, "Paul Coelho");
        Author newAuthor = authorRepository.save(author);
        Book book = new Book(0, "Secret", newAuthor, 30, 10);
        Book newBook = bookRepository.save(book);

        mockMvc
                .perform(get("/book/title/" + newBook.getTitle()))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].title").value("Secret"))
                .andExpect(jsonPath("$[0].authorName").value("Paul Coelho"));
    }


    @Test
    public void whenTwoBooksExistsAndReturnByAuthor() throws Exception {
        orderDetailRepository.deleteAll();
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        Author author = new Author(0, "Paul Coelho");
        Author newAuthor = authorRepository.save(author);
        Book book1 = new Book(0, "Secret", newAuthor, 30, 10);
        Book book2 = new Book(0, "Alchemist", newAuthor, 30, 10);
        Book newBook1 = bookRepository.save(book1);
        Book newBook2 = bookRepository.save(book2);

        mockMvc
                .perform(get("/book/name/" + newBook1.getAuthor().getAuthorName()))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].title").value("Secret"))
                .andExpect(jsonPath("$[1].title").value("Alchemist"))
                .andExpect(jsonPath("$[0].authorName").value("Paul Coelho"))
                .andExpect(jsonPath("$[1].authorName").value("Paul Coelho"));
    }

    @Test
    public void whenBookDoesNotExistAndNoBookReturned() throws Exception {
        orderDetailRepository.deleteAll();
        bookRepository.deleteAll();

        mockMvc
                .perform(get("/book/id/1"))
                .andExpect(content().string(""));
    }

    @Test

    public void whenBookExistsAndDeletedTrueOrElseFalse() throws Exception {
        orderDetailRepository.deleteAll();
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        Author author = new Author(0, "Paul Coelho");
        Author newAuthor = authorRepository.save(author);
        Book book1 = new Book(0, "Secret", newAuthor, 30, 10);
        Book newBook1 = bookRepository.save(book1);

        mockMvc
                .perform(delete("/book/delete/" + newBook1.getId()))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));

        mockMvc
                .perform(delete("/book/delete/" + newBook1.getId()))
                .andExpect(status().isOk())
                .andExpect(content().string("false"));
    }

    @Test
    public void whenValidBookIsAddedAndCreated() throws Exception {
        orderDetailRepository.deleteAll();
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        String json_ownerToCreate =
                "{\"title\": \"Secret\"," +
                        "\"authorName\": \"Paul Coelho\"," +
                        "\"price\": \"30\"," +
                        "\"quantity\": \"10\"}";

        mockMvc
                .perform(post("/book/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json_ownerToCreate)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Secret"))
                .andExpect(jsonPath("$.authorName").value("Paul Coelho"))
                .andExpect(jsonPath("$.price").value("30"))
                .andExpect(jsonPath("$.quantity").value("10"));

        mockMvc
                .perform(post("/book/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json_ownerToCreate)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Secret"))
                .andExpect(jsonPath("$.authorName").value("Paul Coelho"))
                .andExpect(jsonPath("$.price").value("30"))
                .andExpect(jsonPath("$.quantity").value("20"));
    }
}

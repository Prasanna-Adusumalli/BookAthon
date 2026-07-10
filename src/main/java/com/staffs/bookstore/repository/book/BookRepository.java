package com.staffs.bookstore.repository.book;

import com.staffs.bookstore.entity.Author;
import com.staffs.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    List<Book> findBooksByTitleIgnoreCase(String title);

    List<Book> findBooksByAuthor(Author author);

    Book findBookByTitleAndAuthor(String title, Author author);

}

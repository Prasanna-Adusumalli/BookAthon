package com.staffs.bookstore.entity;

import com.staffs.bookstore.dto.NewAccountDTO;
import com.staffs.bookstore.dto.NewBookDTO;
import org.springframework.stereotype.Component;

@Component
public class EntityFactory {
    public Account create(NewAccountDTO newAccountDTO) {
        Address address = createAddress(newAccountDTO.getAddress());
        return new Account(0, newAccountDTO.getFirstName(), newAccountDTO.getLastName(), newAccountDTO.getContactNumber(), address, newAccountDTO.getEmail(),
                newAccountDTO.getPassword(), newAccountDTO.getRole(), newAccountDTO.getToken());

    }

    public Address createAddress(String address) {
        String[] addressParts = address.split(", ");

        return new Address(0,
                addressParts[0],
                addressParts[1],
                addressParts[2],
                addressParts[3], addressParts[4]);
    }

    public Author createAuthor(String authorName) {
        return new Author(0, authorName);
    }

    public Book create(NewBookDTO bookDTO) {
        Author author = createAuthor(bookDTO.getAuthorName());
        return new Book(0, bookDTO.getTitle(), author, bookDTO.getPrice(), bookDTO.getQuantity());
    }

}

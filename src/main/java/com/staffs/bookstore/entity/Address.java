package com.staffs.bookstore.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "address")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
    public int addressId;
    @Column(name = "house_number")
    public String houseNumber;
    public String street;
    public String town;
    public String county;
    public String postcode;

    @Override
    public String toString() {
        return String.format
                ("%s, %s, %s, %s, %s", houseNumber, street, town, county, postcode);
    }
}

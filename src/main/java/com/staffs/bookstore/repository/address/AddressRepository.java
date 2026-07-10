package com.staffs.bookstore.repository.address;

import com.staffs.bookstore.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address, Integer> {
    Address findByHouseNumberAndStreetAndPostcode(String houseNumber, String street, String postcode);
}

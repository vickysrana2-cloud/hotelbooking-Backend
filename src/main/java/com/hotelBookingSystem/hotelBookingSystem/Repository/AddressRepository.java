package com.hotelBookingSystem.hotelBookingSystem.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotelBookingSystem.hotelBookingSystem.Entity.Address;

import java.util.List;
import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

    Optional<Address> findByHotelId(Long hotelId);

    List<Address> findByCityIgnoreCase(String city);

    List<Address> findByStateIgnoreCase(String state);
}

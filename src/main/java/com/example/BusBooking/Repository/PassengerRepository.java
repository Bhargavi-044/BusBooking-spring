package com.example.BusBooking.Repository;

import com.example.BusBooking.Entity.Passenger;
import com.example.BusBooking.Service.PassengerService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger,Long> {
}

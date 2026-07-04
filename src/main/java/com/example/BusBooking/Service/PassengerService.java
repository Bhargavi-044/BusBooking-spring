package com.example.BusBooking.Service;

import com.example.BusBooking.Entity.Passenger;
import com.example.BusBooking.Repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PassengerService {
    @Autowired
    PassengerRepository passengerRepository;
    public Passenger insert(Passenger passenger)
    {
        return passengerRepository.save(passenger);
    }
}

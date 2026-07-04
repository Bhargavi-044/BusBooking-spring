package com.example.BusBooking.Controller;

import com.example.BusBooking.Entity.Passenger;
import com.example.BusBooking.Service.PassengerService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/passenger")
public class PassengerController
{
    @Autowired
    PassengerService passengerService;

    @GetMapping("/csrf")
    public CsrfToken gettoken(HttpServletRequest csrfrequest)
    {
        return (CsrfToken)csrfrequest.getAttribute("_csrf");
    }

    @PostMapping("/insert")
    public Passenger insertdata(@RequestBody Passenger passenger)
    {
        return passengerService.insert(passenger);
    }
}

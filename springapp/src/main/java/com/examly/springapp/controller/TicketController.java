package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class TicketController {
  public String getTicket(@PathVariable int id){
    return "TicketId"+id;
  }
}


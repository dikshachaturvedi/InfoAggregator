package com.example.bookInfo.controller;

import com.example.bookInfo.entity.bookentity;
import com.example.bookInfo.service.bookservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class bookcontroller {

    @Autowired
   private bookservice bs ;
    @GetMapping("/fetching/{name}")
    bookentity fetching(@PathVariable String name){

        return bs.fetchbook(name);
    }

}

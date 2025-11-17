package com.example.live.LMS.controller;

import com.example.live.LMS.entity.Issued;
import com.example.live.LMS.repository.IssuedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issued")
public class IssuedController {

    @Autowired
    private IssuedRepository issuedRepository;

    @GetMapping
    public List<Issued> getAllIssued(){ return issuedRepository.findAll();}

    @GetMapping("/{id}")
    public Issued getIssuedByStudent(@PathVariable Long id) { return issuedRepository.findById(id).get();}

    @GetMapping("/{isbn}")
    public List<Issued> getIssuedByIsbn(@PathVariable String isbn) { return  issuedRepository.findByBook_Isbn(isbn);}

    @PostMapping
    public Issued createIssue(@RequestBody Issued issued) { return issuedRepository.save(issued);}


    //{
    //  "user": { "id": 1001 },
    //  "book": { "isbn": "9780132350884" },
    //  "issuedDate": "2025-11-17"
    //}
}

package com.example.jpademo.service;

import com.example.jpademo.model.Students;
import com.example.jpademo.repo.stuRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service


public class stuService {
    @Autowired
    stuRepo Repo;
    public List<Students> getall() {
        return Repo.findAll();

    }

    public void addstu(Students student) {
        Repo.save(student);
    }

    public void updatestu(Students student) {
        Repo.save(student);
    }

    public void deletestu(int rno) {
        Repo.deleteById(rno);
    }

    public Students getstu(int rno) {
        return Repo.findById(rno).orElse(new Students());
    }

    public List<Students> getstuBytech(String tech) {
        return Repo.findByTech(tech);
    }

    public List<Students> getstuBynameAndTech(String name, String tech) {
        return Repo.findBynameAndTech(name,tech);
    }
}

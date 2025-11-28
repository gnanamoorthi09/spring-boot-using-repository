package com.example.jpademo.controller;

import com.example.jpademo.model.Students;
import com.example.jpademo.service.stuService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})
public class stuController {
    @Autowired
    stuService stuService;

    @GetMapping("students")
public List<Students> getall() {
        return stuService.getall();
    }


    @PostMapping("students")
public String addstu(@RequestBody Students student){
        stuService.addstu(student);
        return "success";
    }

    @PutMapping("students")
    public String updatestu(@RequestBody Students student){
        stuService.updatestu(student);
        return "updated success";
    }

    @DeleteMapping("students/{rno}")
    public String deletestu(@PathVariable int rno){
        stuService.deletestu(rno);
        return "deleted success";
    }
    @GetMapping("students/{rno}")
    public Students getstu(@PathVariable int rno){
        return stuService.getstu(rno);
    }
    @GetMapping("students/tech/{tech}")
    public List<Students> getstuBytech(@PathVariable("tech") String tech){
        return stuService.getstuBytech(tech);
    }
    @GetMapping("students/filter")
    public List<Students> getstuBynameAndTech(@Param("name") String name,@Param("tech") String tech){
        return stuService.getstuBynameAndTech(name,tech);
    }

}


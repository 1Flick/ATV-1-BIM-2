package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ps")
public class service {


    @Autowired
    private repo repo;

    @GetMapping
    public List<cliente> findAll(){
        return  repo.findAll();
    }

    @PostMapping
    public cliente criar(@RequestBody cliente cliente){
        return  repo.save(cliente);
    }

}

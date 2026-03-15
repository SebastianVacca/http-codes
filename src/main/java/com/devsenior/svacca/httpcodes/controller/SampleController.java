package com.devsenior.svacca.httpcodes.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;




@RestController
@RequestMapping("/api/sample")
public class SampleController {

    List<String> list = new ArrayList<>(List.of("Hola", "mundo"));
    
    @GetMapping
    public ResponseEntity<List<String>> getAll() {
        // var list = List.of("Hola", "mundo");
        // var list = List.<String>of();

        if (list.isEmpty()){
            return ResponseEntity.noContent().build();
        } 

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getByID(@PathVariable Integer id) {
        if(id >= list.size()){
            return ResponseEntity.notFound().build();
        }
        var element = list.get(id);
        return ResponseEntity.ok(element);
    }

    @PostMapping
    public ResponseEntity<Integer> create(@RequestBody String entity) {
        list.add(entity);
        return ResponseEntity.created(null).body(list.size() - 1);
    }
    
    
    
}

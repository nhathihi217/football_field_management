package com.example.pbl5.controller;

import com.example.pbl5.model.Field;
import com.example.pbl5.repository.FieldRepository;
import com.example.pbl5.service.FieldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fields")
public class FieldController {

    private final FieldService fieldService;

    public FieldController(FieldService fieldService) {
        this.fieldService = fieldService;
    }

    @GetMapping
    public List<Field> getAllFields() {
        return fieldService.getAllFields();
    }
    @Autowired
    private FieldRepository fieldRepository;

    @PostMapping
    public Field createField(@RequestBody Field field) {
        return fieldRepository.save(field);
    }
}

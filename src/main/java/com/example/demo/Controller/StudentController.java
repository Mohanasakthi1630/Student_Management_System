package com.example.demo.Controller;

import com.example.demo.Entity.Student;
import com.example.demo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/std")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/save")
    public String save(@RequestBody Student student){

        return  service.save(student);
    }

    @GetMapping("/view")
    public List<Student> getAll() {
        return service.getAll();
    }


    @GetMapping("/get/{id}")
    public Student getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PutMapping("/update/{id}")
    public Student update(@PathVariable Integer id, @RequestBody Student student) {
        return service.update(id, student);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        return service.delete(id);
    }
}
package com.example.demo.Service;

import com.example.demo.Entity.Student;
import com.example.demo.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public String save(Student student){
        repository.save(student);
        return "Successfully Saved";
    }

    public List<Student> getAll() {

        return (List<Student>) repository.findAll();
    }
    public Student getById(Integer id) {

        return repository.findById(id).orElse(null);
    }
    public Student update(Integer id, Student student) {
        Student existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(student.getName());
            existing.setLoc(student.getLoc());
            return repository.save(existing);
        }
        return null;
    }
    public String delete(Integer id) {
        repository.deleteById(id);
        return "Deleted Successfully";
    }
}

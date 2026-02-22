package com.example.demo.common.controller;

import com.example.demo.common.dto.StudentRequest;
import com.example.demo.common.dto.StudentResponse;
import com.example.demo.common.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService){
      this.studentService =studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Void> create(@RequestBody StudentRequest studentRequest){
        studentService.saveStudent(studentRequest);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<StudentResponse>> getAll(){
        List<StudentResponse> studentResponseList = studentService.findAll();
        return ResponseEntity.ok(studentResponseList);
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<StudentResponse> getByID(@PathVariable Long id) {
        StudentResponse studentResponse = studentService.findById(id);
        return  ResponseEntity.ok(studentResponse);
    }


}

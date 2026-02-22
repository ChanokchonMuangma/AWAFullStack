package com.example.demo.common.service;

import com.example.demo.common.dto.StudentRequest;
import com.example.demo.common.dto.StudentResponse;
import com.example.demo.common.entity.StudentEntity;
import com.example.demo.common.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void saveStudent(StudentRequest studentRequest) {
        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setName(studentRequest.getName());
        studentEntity.setName_ID(studentRequest.getName_ID());
        studentEntity.setSubject(studentRequest.getSubject());
        studentEntity.setScore(studentRequest.getScore());
        studentEntity.setGrade(studentRequest.getGrade());
        studentRepository.save(studentEntity);
    }

    public List<StudentResponse> findAll(){
        List<StudentResponse> studentResponseList = new ArrayList<>();
        List<StudentEntity> studentEntities = (List<StudentEntity>) studentRepository.findAll();
        for(int i = 0; i < studentEntities.size(); i++){
            StudentResponse studentResponse = new StudentResponse();
            studentResponse.setID(studentEntities.get(i).getID());
            studentResponse.setName(studentEntities.get(i).getName());
            studentResponse.setName_ID(studentEntities.get(i).getName_ID());
            studentResponse.setSubject(studentEntities.get(i).getSubject());
            studentResponse.setScore(studentEntities.get(i).getScore());
            studentResponse.setGrade(studentEntities.get(i).getGrade());
            studentResponseList.add(studentResponse);
        }
        return studentResponseList;
    }

    public StudentResponse findById(Long id) {
        StudentEntity studentEntity = studentRepository.findById(id).get();
        StudentResponse studentResponse = new StudentResponse();
        studentResponse.setID(studentEntity.getID());
        studentResponse.setName(studentEntity.getName());
        studentResponse.setName_ID(studentEntity.getName_ID());
        studentResponse.setSubject(studentEntity.getSubject());
        studentResponse.setScore(studentEntity.getScore());
        studentResponse.setGrade(studentEntity.getGrade());
        return studentResponse;
    }
}

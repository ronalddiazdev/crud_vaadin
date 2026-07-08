package com.vaadin.crud.service.imp;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.vaadin.crud.entity.Student;
import com.vaadin.crud.repository.StudentRepository;
import com.vaadin.crud.service.StudentService;

@Service
public class StudentServiceImp implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImp(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public void save(Student student) {
        studentRepository.save(student);
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student findById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public List<Student> findBySubString(String subString) {
        return null;
    }

    @Override
    public List<Student> findByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public void deleteAll(Set<Student> students) {
        studentRepository.deleteAll(students);
    }

}

package com.vaadin.crud.service;

import java.util.List;
import java.util.Set;

import com.vaadin.crud.entity.Student;

public interface StudentService {

    public void save(Student student);
    public List<Student> findAll();
    public Student findById(Long id);
    public void deleteById(Long id);
    public List<Student> findBySubString(String subString);
    public List<Student> findByName(String name);
    public void deleteAll(Set<Student> students);



}

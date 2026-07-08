package com.vaadin.crud.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
@Table
public class Student {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.AUTO)
    private Long id;

    @NotEmpty(message = "El nombre no puede estar vacío")
    private String name;

    @NotEmpty(message = "El apellido no puede estar vacío")
    private String lastName;

    @Min(value = 18, message = "La edad debe ser mayor a 18")
    @Max(value = 100, message = "La edad debe ser menor a 100")
    @NotNull(message = "La edad no puede estar vacía")
    private int age;
    
    @Email(message = "El email no es válido")
    @NotEmpty(message = "El email no puede estar vacío")
    private String email;

    @NotEmpty(message = "La dirección no puede estar vacía")
    private String address;

    //@NotEmpty(message = "El estado no puede estar vacío")
    @ManyToOne
    private Status status;

    public Student() {
    
    }

    public Student(String name, String lastName, int age, String email, String address, Status status) {
        this.name = name;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
        this.address = address;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    public Status getStatus() {
        return status;
    }


    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", lastName=" + lastName + ", age=" + age + ", email=" + email
                + ", address=" + address + ", status=" + status + "]";
    }
}

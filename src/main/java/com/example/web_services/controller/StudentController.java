package com.example.web_services.controller;

import com.example.web_services.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();
    private int currentId = 1;

    // CREATE
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        student.setId(currentId++);
        students.add(student);
        return student;
    }

    // READ ALL
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        Optional<Student> student = students.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
        return student.orElse(null);
    }

    // READ BY ID
    @GetMapping("/param")
    public Student getStudentByIdParam(@RequestParam int id,  @RequestParam String name) {
        Optional<Student> student = students.stream()
                .filter(s -> s.getId() == id
                && s.getName().equals(name))
                .findFirst();
        //jadi disini saya gunakan filter sebagai menyaring data dan dimana setiap course (s ->), dia akan mengambil data id
        //== id itu berarti ambil course dengan id yang cocok yang udah dikirim
        //c.getName().equals(name) juga artinya mengambil course yang namanya cocok.
        //kenapa dia pake &&? artinya dua dua nya dari si ID dan NAME harus benar, kalau mau salah satunya bisa pake or (kalau ga salah hehehe)
        //find first disini itu unutk mengambil data yang pertama aja kalau ada beberapa hasil data yang duplikat
        return student.orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {
        for (Student student : students) {
            if (student.getId() == id) {
                student.setName(updatedStudent.getName());
                student.setAge(updatedStudent.getAge());
                return student;
            }
        }
        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        return removed ? "Student deleted successfully." : "Student not found.";
    }
}

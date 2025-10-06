package com.example.web_services.controller;

import com.example.web_services.model.Course;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private List<Course> courses = new ArrayList<>();
    private int currentId = 1;

    // CREATE
    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        course.setId(currentId++);
        courses.add(course);
        return course;
    }

    // READ ALL
    @GetMapping
    public List<Course> getAllCourses() {
        return courses;
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable int id) {
        Optional<Course> course = courses.stream()
                .filter(c -> c.getId() == id)
                .findFirst();
        return course.orElse(null);
    }

    // READ BY PARAMETER
    @GetMapping("/param")
    public Course getCourseByParam(@RequestParam int id, @RequestParam String name) {
        Optional<Course> course = courses.stream()
                .filter(c -> c.getId() == id && c.getName().equals(name))
                .findFirst();
        //jadi disini saya gunakan filter sebagai menyaring data dan dimana setiap course (c ->), dia akan mengambil data id
        //== id itu berarti ambil course dengan id yang cocok yang udah dikirim
        //c.getName().equals(name) juga artinya mengambil course yang namanya cocok.
        //kenapa dia pake &&? artinya dua dua nya dari si ID dan NAME harus benar, kalau mau salah satunya bisa pake or (kalau ga salah hehehe)
        //find first disini itu unutk mengambil data yang pertama aja kalau ada beberapa hasil data yang duplikat
        return course.orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable int id, @RequestBody Course updatedCourse) {
        for (Course course : courses) {
            if (course.getId() == id) {
                course.setName(updatedCourse.getName());
                course.setCredit(updatedCourse.getCredit());
                return course;
            }
        }
        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable int id) {
        boolean removed = courses.removeIf(c -> c.getId() == id);
        return removed ? "Course deleted successfully." : "Course not found.";
    }
}

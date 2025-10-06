package com.example.web_services.controller;

import com.example.web_services.model.Lecturer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/lecturers")
public class LecturerController {

    private List<Lecturer> lecturers = new ArrayList<>();
    private int currentId = 1;

    // CREATE
    @PostMapping
    public Lecturer createLecturer(@RequestBody Lecturer lecturer) {
        lecturer.setId(currentId++);
        lecturers.add(lecturer);
        return lecturer;
    }

    // READ ALL
    @GetMapping
    public List<Lecturer> getAllLecturers() {
        return lecturers;
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Lecturer getLecturerById(@PathVariable int id) {
        Optional<Lecturer> lecturer = lecturers.stream()
                .filter(l -> l.getId() == id)
                .findFirst();
        return lecturer.orElse(null);
    }

    // READ BY PARAMETER (optional tambahan)
    @GetMapping("/param")
    public Lecturer getLecturerByParam(@RequestParam int id, @RequestParam String name) {
        Optional<Lecturer> lecturer = lecturers.stream()
                .filter(l -> l.getId() == id && l.getName().equals(name))
                .findFirst();
        //jadi disini saya gunakan filter sebagai menyaring data dan dimana setiap course (l ->), dia akan mengambil data id
        //== id itu berarti ambil course dengan id yang cocok yang udah dikirim
        //c.getName().equals(name) juga artinya mengambil course yang namanya cocok.
        //kenapa dia pake &&? artinya dua dua nya dari si ID dan NAME harus benar, kalau mau salah satunya bisa pake or (kalau ga salah hehehe)
        //find first disini itu unutk mengambil data yang pertama aja kalau ada beberapa hasil data yang duplikat
        return lecturer.orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Lecturer updateLecturer(@PathVariable int id, @RequestBody Lecturer updatedLecturer) {
        for (Lecturer lecturer : lecturers) {
            if (lecturer.getId() == id) {
                lecturer.setName(updatedLecturer.getName());
                lecturer.setSubject(updatedLecturer.getSubject());
                return lecturer;
            }
        }
        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteLecturer(@PathVariable int id) {
        boolean removed = lecturers.removeIf(l -> l.getId() == id);
        return removed ? "Lecturer deleted successfully." : "Lecturer not found.";
    }

    @GetMapping("/test")
    public String test() {
        return "Lecturer controller active!";
    }
}

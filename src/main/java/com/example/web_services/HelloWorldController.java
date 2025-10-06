package com.example.web_services;


import org.springframework.web.bind.annotation.*;

@RestController
public class HelloWorldController {

    private String currentName = "Udin";

    // GET: /hello
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, My Name is " + currentName;
    }

    // GET: /myname?name=...
    @GetMapping("/myname")
    public String myName(@RequestParam String name) {
        return "Hello, My Name is " + name;
    }

    // POST: /myname
    @PostMapping("/myname")
    public String createName(@RequestBody String name) {
        this.currentName = name;
        return "Name created: " + name;
    }

    // PUT: /myname
    @PutMapping("/myname")
    public String updateName(@RequestBody String name) {
        this.currentName = name;
        return "Name updated to: " + name;
    }

    // DELETE: /myname
    @DeleteMapping("/myname")
    public String deleteName() {
        this.currentName = "Udin"; // Reset ke default
        return "Name deleted. Reset to default.";
    }
}


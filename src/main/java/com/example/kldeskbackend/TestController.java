package com.example.kldeskbackend;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins="*")
@RestController
@RequestMapping("/projects")
public class TestController {

private final ProjectRepository repo;

public TestController(ProjectRepository repo){
this.repo = repo;
}

@GetMapping
public List<Project> all(){
return repo.findAll();
}

@PostMapping
public Project add(@RequestBody Project p){
return repo.save(p);
}

}
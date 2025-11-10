package com.Basic.CurdOperations.Controller;

import com.Basic.CurdOperations.Entity.Student;
import com.Basic.CurdOperations.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/api")
public class StudentController {
    @Autowired
    StudentRepo studentRepo;

    @PostMapping("/students")
    public ResponseEntity<Student>  save(@RequestBody Student student){
return new ResponseEntity<>(studentRepo.save(student), HttpStatus.CREATED);
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAlL(Student student){
        return new ResponseEntity<>(studentRepo.findAll(),HttpStatus.OK);
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){
        Optional<Student> stud=studentRepo.findById(id);
        if(stud.isPresent()){
            return new ResponseEntity<>(stud.get(),HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }
    @PutMapping("/students/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id,@RequestBody Student stud){
        Optional<Student> student=studentRepo.findById(id);
        if(student.isPresent()){
            student.get().setName(stud.getName());
            student.get().setCity(stud.getCity());
            student.get().setEmail(stud.getEmail());
            return new ResponseEntity<>(studentRepo.save(student.get()),HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }
    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        Optional<Student> student=studentRepo.findById(id);
        if(student.isPresent()){
            studentRepo.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }
}

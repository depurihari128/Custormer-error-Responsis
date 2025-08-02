package com.example.demo;

import com.example.demo.Entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {
    private List<Student> theStudent;
    @PostConstruct
    public void loadData(){
        theStudent=new ArrayList<>();
        theStudent.add(new Student("santhosh","peddinti"));
        theStudent.add(new Student("Hari","Depuri"));
        theStudent.add(new Student("Krishna","depuri"));
    }
    @GetMapping("/Students")
    public List<Student> getStudents(){
        return theStudent;

    };
    @GetMapping("/Students/{StudentId}")
    public Student getStudents(@PathVariable int StudentId){
        if((StudentId>=theStudent.size())||(StudentId<0)){
                    throw new CustomerException("Student Not fount"+StudentId);
        }
        return theStudent.get(StudentId);
    };
    @ExceptionHandler
    public ResponseEntity<CustomererrorResponse> handleException(CustomerException exc){
        CustomererrorResponse error=new CustomererrorResponse();
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler
    public ResponseEntity<CustomererrorResponse> handleException(Exception exc){
        CustomererrorResponse error=new CustomererrorResponse();
        error.setStatus(HttpStatus.BAD_GATEWAY.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(error,HttpStatus.BAD_GATEWAY);
    }

}

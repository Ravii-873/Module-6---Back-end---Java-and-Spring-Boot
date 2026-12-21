package dev.ravi.spring_1;

import org.springframework.stereotype.Repository;

@Repository
public class MyRepository {
    private final String[] STUDENTS = {"Arthur", "Giovana", "Helena", "Ravi"};

    public String sayHelloToStudent(int id){
        return "Hello, " + STUDENTS[id];
    }
}
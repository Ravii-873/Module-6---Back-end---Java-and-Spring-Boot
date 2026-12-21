package dev.ravi.spring_1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MyService {
    @Autowired
    private MyRepository myRepository;
    
    public String sayHello(int id){
        System.out.println("~ Chamando endpoint /hello/" + id);
        return this.myRepository.sayHelloToStudent(id);
    }
}

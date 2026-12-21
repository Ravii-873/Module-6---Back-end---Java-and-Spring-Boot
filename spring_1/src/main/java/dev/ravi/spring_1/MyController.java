package dev.ravi.spring_1;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class MyController {
    @Autowired
    private MyService myService;

    @GetMapping("/hello/0")
    public String helloControlling0(){
        return this.myService.sayHello(0);
    }
    @GetMapping("/hello/1")
    public String helloControlling1(){
        return this.myService.sayHello(1);
    }
    @GetMapping("/hello/2")
    public String helloControlling2(){
        return this.myService.sayHello(2);
    }
    @GetMapping("/hello/3")
    public String helloControlling3(){
        return this.myService.sayHello(3);
    }
}

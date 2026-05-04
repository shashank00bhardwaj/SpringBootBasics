package com.shashank.SpringBootDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

// @Component will tell spring that this class's object need to be managed by spring
@Component
public class Programmer {
    /*
    * Spring will keep objects of classes laptop and programmer
    * but to tell spring that we need object of laptop to be wired to this laptop object in the
    * programmer class, we need to use @Autowired
    *
    * One way to access the object of laptop class is using the context. But it is only
    * available in the main() so elsewhere we need to use @Autowired
    * */
    @Autowired
    Laptop laptop;
    public void code(){
        System.out.println("Written code.");
        laptop.compile();
    }
}

package com.shashank.SpringBootDemo.Model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// @Component will tell spring boot that this class's object need to be managed by spring
@Component
public class Programmer {
    @Value("37")
    private int temp;
    /*
    * Spring boot will keep objects of classes laptop and programmer
    * but to tell spring boot that we need object of laptop to be wired to this laptop object in the
    * programmer class, we need to use @Autowired
    *
    * One way to access the object of laptop class is using the context. But it is only
    * available in the main() so elsewhere we need to use @Autowired
    * */

    private Computer computer;

    public int getTemp() {
        return temp;
    }

    public void setTemp(int temp) {
        this.temp = temp;
    }

    public Computer getComputer() {
        return computer;
    }
    @Autowired
//    @Qualifier("the_desktop")
    public void setComputer(Computer computer) {
        this.computer = computer;
    }

    public void code(){
        this.computer.on();
        System.out.println("Written code.");
    }
}

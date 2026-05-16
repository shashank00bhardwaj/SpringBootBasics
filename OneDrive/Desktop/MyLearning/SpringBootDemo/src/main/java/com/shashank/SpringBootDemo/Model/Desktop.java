package com.shashank.SpringBootDemo.Model;

import org.springframework.stereotype.Component;

@Component("the_desktop")
public class Desktop implements Computer{
    @Override
    public void on(){
        System.out.println("Desktop is ready to code!!");
    }
}

package com.shashank.SpringBootDemo.Model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("the_laptop")
@Primary
public class Laptop implements Computer{
    @Value("Standard")
    private String type;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public void on(){
        System.out.println("Laptop is ready to code!!");
    }
}

/*
* Controller -- accept/send data to the user
* Service -- perform any processing if needed on the request/response. It sometimes need data to do the
* processing which it achieves with the help of DAO
* Repository(DAO) -- interact with the database
* */
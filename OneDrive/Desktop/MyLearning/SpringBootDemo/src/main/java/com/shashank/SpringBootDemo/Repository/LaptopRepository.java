package com.shashank.SpringBootDemo.Repository;

import com.shashank.SpringBootDemo.Model.Laptop;
import org.springframework.stereotype.Repository;

@Repository
public class LaptopRepository {
    public void addLaptopToDB(Laptop laptop){
        if(laptop.getType().equalsIgnoreCase("gaming")) {
            System.out.println("Added in list of gaming laptops");
        }else{
            System.out.println("Added in list of standard laptops");
        }
    }
}

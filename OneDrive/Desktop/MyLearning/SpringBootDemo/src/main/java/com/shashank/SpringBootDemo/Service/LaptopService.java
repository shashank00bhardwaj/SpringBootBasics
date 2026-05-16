package com.shashank.SpringBootDemo.Service;

import com.shashank.SpringBootDemo.Model.Laptop;
import com.shashank.SpringBootDemo.Repository.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {
    @Autowired
    LaptopRepository laptopRepository;
    public void addLaptop(Laptop laptop){
        // processing
        if(laptop.getType().equalsIgnoreCase("gaming")){
            laptopRepository.addLaptopToDB(laptop);
        }else{
            laptopRepository.addLaptopToDB(laptop);
        }
    }
}

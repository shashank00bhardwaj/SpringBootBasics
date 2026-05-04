package com.shashank.SpringBootDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootDemoApplication {

	public static void main(String[] args) {
		// Inversion of Control
		// --> JVM
		//     ---> IOC Container
		//             ---> Objects
		// Dependency Injection
		ApplicationContext context = SpringApplication.run(SpringBootDemoApplication.class, args);
		/* Not desirable because we want the object to be managed by spring rather than by us
			Programmer programmer = new Programmer();
			programmer.code();
		 */
		Programmer programmer = context.getBean(Programmer.class);
		programmer.code();
	}

}

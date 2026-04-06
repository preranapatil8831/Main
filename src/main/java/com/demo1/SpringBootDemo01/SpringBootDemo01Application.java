package com.demo1.SpringBootDemo01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootDemo01Application {

	public static void main(String[] args) {

		ApplicationContext context=SpringApplication.run(SpringBootDemo01Application.class, args);
		Student stud= context.getBean(Student.class);
		stud.study();
	}

}

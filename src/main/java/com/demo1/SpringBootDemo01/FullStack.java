package com.demo1.SpringBootDemo01;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class FullStack {
    public FullStack() {
        System.out.println("Fullstack Constructor");
    }

    public void learn() {
        System.out.println("Learning Fullstack");
    }
}


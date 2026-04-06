package com.demo1.SpringBootDemo01;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

 @Component
// @Primary
    public class Angular implements Compcare {
        public Angular() {
            System.out.println("Angular Constructor");
        }

        public void learn(){
            System.out.println("learning Angular");
        }
    }


package com.demo1.SpringBootDemo01;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


@Component

public class Student {
    @Autowired
    @Qualifier("angular")
    private Compcare comp;

//    @Autowired
//    public Student(Angular angular) {
//        this.angular = angular;
//    }
//
//    public Angular getAngular() {
//        return angular;
//    }

//    private Compcare comp;
//
//    public Compcare getComp() {
//        return comp;
//    }
//
//    public void setComp(Compcare comp) {
//        this.comp = comp;
//    }

    public Student() {
        System.out.println("student constructor");
    }

    void study(){
        System.out.println("Learning...");
        comp.learn();
    }
}



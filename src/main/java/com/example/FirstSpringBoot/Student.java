package com.example.FirstSpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class Student {

//    public Student(){
//        System.out.println("Student is created");
//    }
//    @Autowired

//    @Autowired
//    public void setPen(Pen pen) {
//        this.pen = pen;
//    }
//    @Autowired
//    public Student(Pen pen) {
//        this.pen = pen;
//    }

    @Autowired
    @Qualifier("pencil")
    private Writer writer;

    public void show(){
        System.out.println("Hello World");
    }
    public void writeExam(){
        writer.write();
    }
}

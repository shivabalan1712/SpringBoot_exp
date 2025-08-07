package com.example.FirstSpringBoot;

import org.springframework.stereotype.Component;

@Component
public class Sketch implements Writer{
    @Override
    public void write() {
        System.out.println("Writing using sketch");
    }
}

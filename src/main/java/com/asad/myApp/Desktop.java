package com.asad.myApp;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Desktop implements Computer{

    public void compile() {

        System.out.println("Compiling with 0 bug but faster");
    }
}

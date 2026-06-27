package com.asad.myApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {

//@Autowired
//@Qualifier("desktop")
private Computer comp;


@Autowired
@Qualifier("desktop")
public void setComp(Computer comp)
{
    this.comp = comp;
}


public Dev(Computer comp){
    this.comp = comp;
}

public void build() {
    System.out.println("Working on awesome Project");
    comp.compile();
}

}

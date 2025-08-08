package com.example.mylab4;

import java.time.LocalDate;

public  abstract class  Note {

    //Attribute
    public String title;
    String createdDate;


    //Method
    abstract void display();
//title:context(CreateDate)
//System.out.println(title+":"content+"("+createdDate+")");


    /*void  getSummary(){
         System.out.println(title);
         System.out.println(createdDate);
         //System.out.println(title+":"content+"("+createdDate+")");
        }
}*/
}

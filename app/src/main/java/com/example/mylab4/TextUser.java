package com.example.mylab4;

public class TextUser extends User{
    private String TextName;

    //setter method
    public void setTextName(String NameUser){
        this.TextName = NameUser;

    }

    //getter method
    public String getTextName(){
        return TextName;

    }

    //method
    public String getSummary(){
        return username+":("+email+")";



    }




}
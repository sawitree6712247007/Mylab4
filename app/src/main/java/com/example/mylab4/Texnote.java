package com.example.mylab4;

import android.provider.ContactsContract;

 class Textnote extends Note {
    public String title;
    public String createdDate;
    //Attribute
    String textContent ;

    //getter method
    public String getTextContent(){
        return textContent;
    }

    //setter metthod
    public void setTextContent(String inputText){
        this.textContent = inputText;
    }

    //metthod
    @Override
    public void  display() {
        System.out.println(title + ":" + textContent + "(" + createdDate + ")");
    }
}
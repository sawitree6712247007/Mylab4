package com.example.mylab4;

import java.util.List;

class CheckListNote extends Textnote {
    //Attribute
    List<String> itemlist;
    private String CheckListNote;

    //getter method
    public String getTexContent() {
        return CheckListNote;
    }

    //setter method
    void setTexContent(String inputText) {
        this.CheckListNote = inputText;
    }

    //metthod
    @Override
    public void display() {

        System.out.println(title);
        System.out.println(itemlist);
        System.out.println("Date:" + createdDate);


    }
}
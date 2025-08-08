package com.example.mylab4;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public static void main (String[] args) {
       /*Note note1 = new Note();
       note1.createdDate = 18/7/2568;
       note1.title = "Last day";
       note1.content = "Don't forget, this is your study email.";
       note1.getSummary();*/

        Textnote textNote1 = new Textnote();
        textNote1.title = "Last day";
        //textNote1.textContent = "Don't forget, this is your study email.";
        textNote1.setTextContent("Don't forget, this is your study email.");
        textNote1.createdDate = "18/7/2568";
        textNote1.display();

        User user1 = new User();
        user1.username = "sawitree";
        user1.email = "sawitree.see67@psru.ac.th";
        user1.Remind_yourself();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }


}

package com.example.recyclerandcardview;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Toolbar
        MaterialToolbar topAppBar = findViewById(R.id.toolbar);
        setSupportActionBar(topAppBar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Student Profiles");
        }

        // RecyclerView
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        ArrayList<ProfileItem> list = new ArrayList<>();

        list.add(new ProfileItem(
                "Ahsan Wajih",
                "ahsan@gmail.com",
                "Faisalabad",
                "C++, C#, Android"
        ));

        list.add(new ProfileItem(
                "Ali Khan",
                "ali@gmail.com",
                "Lahore",
                "Java, Kotlin"
        ));

        list.add(new ProfileItem(
                "Hamza",
                "hamza@gmail.com",
                "Islamabad",
                "Python, AI"
        ));

        list.add(new ProfileItem(
                "Soban",
                "soban@gmail.com",
                "Faisalabad",
                "Python, AI"
        ));

        ProfileAdapter adapter = new ProfileAdapter(list);
        recyclerView.setAdapter(adapter);
    }
}
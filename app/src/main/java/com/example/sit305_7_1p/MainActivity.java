package com.example.sit305_7_1p;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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




        Button createPostBtn = findViewById(R.id.createPostBtn);
        Button showPostsBtn = findViewById(R.id.showPostsBtn);

        createPostBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CreatePostFrag createPostFrag = new CreatePostFrag();
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainerView, createPostFrag)
                        .addToBackStack(null)
                        .commit();
            }
        });

        showPostsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ViewPostFrag viewPostFrag = ViewPostFrag.newInstance();
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainerView, viewPostFrag)
                        .addToBackStack(null)
                        .commit();
            }
        });
    }
}
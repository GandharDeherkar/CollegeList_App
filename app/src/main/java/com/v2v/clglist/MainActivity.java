package com.v2v.clglist;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText nameET, locationET;
    Button btn;
    RecyclerView recyclerView;
    List<com.v2v.clglist.Collage> collageList;
    CollageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameET = findViewById(R.id.name);
        locationET = findViewById(R.id.location);
        btn = findViewById(R.id.btn);
        recyclerView = findViewById(R.id.recyclerView);

        collageList = new ArrayList<com.v2v.clglist.Collage>();
        collageList.add(new Collage("AIT", "Vita")); // Pre-added item

        adapter = new CollageAdapter(this, collageList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btn.setOnClickListener(view -> {
            String name = nameET.getText().toString().trim();
            String location = locationET.getText().toString().trim();

            if (name.isEmpty() || location.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter both name and location", Toast.LENGTH_SHORT).show();
            } else {
                collageList.add(new com.v2v.clglist.Collage(name, location));
                adapter.notifyItemInserted(collageList.size() - 1);
                nameET.setText("");
                locationET.setText("");
            }
        });
    }
}

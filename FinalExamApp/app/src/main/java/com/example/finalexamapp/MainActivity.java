package com.example.finalexamapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etEmail;
    private DatabaseHelper db;
    private ContactAdapter adapter;
    private long selectedId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        RecyclerView rv = findViewById(R.id.rvContacts);

        db = new DatabaseHelper(this);

        adapter = new ContactAdapter(new ContactAdapter.Listener() {
            @Override
            public void onClick(Contact c) {
                selectedId = c.id;
                etName.setText(c.name);
                etEmail.setText(c.email);
            }

            @Override
            public void onDelete(Contact c) {
                db.delete(c.id);
                if (selectedId == c.id) clearForm();
                refresh();
            }
        });
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            if (TextUtils.isEmpty(name)) {
                etName.setError("Name is required");
                return;
            }
            db.add(name, email);
            clearForm();
            refresh();
        });

        btnUpdate.setOnClickListener(v -> {
            if (selectedId == -1) {
                Toast.makeText(this, "Select a contact from the list first",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            if (TextUtils.isEmpty(name)) {
                etName.setError("Name is required");
                return;
            }
            db.update(selectedId, name, email);
            clearForm();
            refresh();
        });

        refresh();
    }

    private void refresh() {
        adapter.setData(db.getAll());
    }

    private void clearForm() {
        selectedId = -1;
        etName.setText("");
        etEmail.setText("");
    }
}

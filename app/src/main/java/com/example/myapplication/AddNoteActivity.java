package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {

    EditText etTitle, etContent;
    int position = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);

        // MODE EDIT
        if (getIntent().hasExtra("title")) {
            etTitle.setText(getIntent().getStringExtra("title"));
            etContent.setText(getIntent().getStringExtra("content"));
            position = getIntent().getIntExtra("position", -1);
        }
    }

    @Override
    public void onBackPressed() {
        String title = etTitle.getText().toString().trim();
        String content = etContent.getText().toString().trim();

        // AUTO SAVE JIKA ADA ISI
        if (!title.isEmpty() || !content.isEmpty()) {
            Intent intent = new Intent();
            intent.putExtra("title", title);
            intent.putExtra("content", content);
            intent.putExtra("position", position);
            setResult(RESULT_OK, intent);
        }

        finish(); // kembali ke MainActivity
    }
}

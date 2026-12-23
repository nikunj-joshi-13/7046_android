package com.example.myapp;

import android.os.Bundle;
import android.view.*;
import android.widget.*;
import android.content.*;
import android.net.Uri;
import android.graphics.Color;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        findViewById(R.id.s).setOnClickListener(v -> {
            Toast.makeText(this, ((EditText) findViewById(R.id.e)).getText().toString(), Toast.LENGTH_SHORT).show();
        });
    }
}

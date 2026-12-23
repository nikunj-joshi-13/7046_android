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
        log("onCreate");
    }
    @Override protected void onStart() { super.onStart(); log("onStart"); }
    @Override protected void onResume() { super.onResume(); log("onResume"); }
    @Override protected void onPause() { super.onPause(); log("onPause"); }
    @Override protected void onStop() { super.onStop(); log("onStop"); }
    @Override protected void onRestart() { super.onRestart(); log("onRestart"); }
    @Override protected void onDestroy() { super.onDestroy(); log("onDestroy"); }
    void log(String s) {
        Log.d("LIFE", s);
        Toast.makeText(this, s, Toast.LENGTH_SHORT).show();
    }
}

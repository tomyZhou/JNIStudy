package com.example.jnistudy

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.test.NativeLib
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var tv_hello: TextView = findViewById<TextView>(R.id.tv_hello)

        var nativeLib = NativeLib();
        findViewById<Button>(R.id.bt_load).setOnClickListener {
            var str = nativeLib.stringFromJNI()
            tv_hello.setText(str);
        }

    }
}
package com.example.dspm_taller19;

import android.os.Bundle;
import android.widget.*;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {
    TextView tv2, tv3;
    ImageView img;

    String data, data2;

    int images;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        img = findViewById(R.id.img1);
        tv2 = findViewById(R.id.tv2);
        tv3 = findViewById(R.id.tv3);

        getData();
        setData();
    }

    private void getData() {
        if (getIntent().hasExtra("images") && getIntent().hasExtra("data") && getIntent().hasExtra("data2")){
            images = getIntent().getIntExtra("images", 1);
            data = getIntent().getStringExtra("data");
            data2 = getIntent().getStringExtra("data2");

        }else {
            Toast.makeText(this, "no hay datos", Toast.LENGTH_SHORT).show();
        }
    }

    private void setData(){
        tv2.setText(data);
        tv3.setText(data2);
        img.setImageResource(images);
    }



}
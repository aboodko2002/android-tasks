package com.example.hellotoast;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Color;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hellotoast.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private  int mCount= 0;
    TextView counter;
    Button resetButton;
    Button countButton;

    public static ActivityMainBinding mainBinding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        //جلب النتغيرات المرادة عن طريق الايدي الخاص بيه
        counter = findViewById(R.id.text_display_count);
        resetButton = findViewById(R.id.button_zero);
        countButton = findViewById(R.id.button_count);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void show_toast(View view){
        Toast.makeText(this, "Hello Toast", Toast.LENGTH_SHORT).show();
    }

    @SuppressLint("ResourceAsColor")
    public void showCount(View view) {
        mCount++; // Increment the count
        mainBinding.textDisplayCount.setText(String.valueOf(mCount));
        if (mCount > 0) {
            countButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#4CAF50")));
            resetButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FF9800")));
        }

    }
    public void showZero(View v) {
        mCount = 0;
        //عرفت ال text view على متغير فوق وعرفت عن طريقه جلبه بالايدي الخاص بيه اسهل الي
        counter.setText(String.valueOf(mCount));
        countButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#0E26AD")));
        resetButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#BFBFBF")));

    }

}
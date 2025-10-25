package com.example.foodappandroid.admin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.foodappandroid.AddFoodActivity;
import com.example.foodappandroid.LoginActivity;
import com.example.foodappandroid.R;
import com.example.foodappandroid.sqlite.DBHelper;

public class AdminMainActivity extends AppCompatActivity {
    Button btnDangXuat;
    public static DBHelper dbAdmin;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_main);
        dbAdmin = new DBHelper(this);
        mapping();
        addAction();
    }

    private void addAction() {
        btnDangXuat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminMainActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }

    //Hàm mở theo từng danh mục
    public void openCategory(View v) {
        switch (v.getId()) {
            case R.id.lnDSFood:
                Intent intent2 = new Intent(AdminMainActivity.this,AdminFoodActivity.class);
                startActivity(intent2);
                break;
            case R.id.lnAddFood:
                Intent intent3 = new Intent(AdminMainActivity.this, AddFoodActivity.class);
                startActivity(intent3);
                break;
            case R.id.lnQLTK:
                Intent intent4 = new Intent(AdminMainActivity.this, AdminAccountActivity.class);
                startActivity(intent4);
                break;
        }
    }

    private void mapping() {
        btnDangXuat = findViewById(R.id.btnDangXuat);
    }
}

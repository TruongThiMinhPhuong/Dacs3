package com.example.foodappandroid;

import static com.example.foodappandroid.sqlite.DBHelper.TB_USER;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.foodappandroid.sqlite.DBHelper;

public class MainActivity extends AppCompatActivity {
TextView txtNameUser;
ImageView imgProfile,imgLogOut;
Button btnXemAll;
int accountID = 0;
    public static DBHelper dbHelper;
    public static String dbName = "food.sqlite";
    public static final String TB_FOOD="food";
    public static final String FOODCATEGORYID="categoryid";
    public static final String FOOD_NAME="foodname";
    public static final String ANH="anh";
    public static final String VIDEO="video";
    public static final String ADDRESS="address";
    public static final String TACGIA="tacgia";
    public static final String CONGTHUC="congthuc";
    public static final String MOTADAI="motadai";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        dbHelper = new DBHelper(this);
        mapping();
        addAction();
        Intent intent = getIntent();
        String user = intent.getStringExtra("user");
    }

    //Hàm mở theo từng danh mục
    public void openCategory(View v) {
        switch (v.getId()) {
            case R.id.lnDrink:
                Intent intent = new Intent(MainActivity.this,DrinkActivity.class);
                startActivity(intent);
                break;
            case R.id.lnMeat:
                Intent intent1 = new Intent(MainActivity.this,MeatActivity.class);
                startActivity(intent1);
                break;
            case R.id.lnRice:
                Intent intent2 = new Intent(MainActivity.this,RiceActivity.class);
                startActivity(intent2);
                break;
            case R.id.lnSalad:
                Intent intent3 = new Intent(MainActivity.this,SaladActivity.class);
                startActivity(intent3);
                break;
            case R.id.lnFish:
                Intent intent4 = new Intent(MainActivity.this,FishActivity.class);
                startActivity(intent4);
                break;
            case R.id.lnMonNuong:
                Intent intent5 = new Intent(MainActivity.this,NuongActivity.class);
                startActivity(intent5);
                break;
        }
    }

    private void addAction() {
        btnXemAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this,ListFoodActivity.class);
                startActivity(intent);
            }
        });
        imgLogOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this,LoginActivity.class);
                startActivity(intent);
            }
        });
    }
    private void mapping() {
        imgProfile = findViewById(R.id.imgProfile);
        imgLogOut = findViewById(R.id.imgLogOut);
        txtNameUser = findViewById(R.id.txtNameUser);
        btnXemAll = findViewById(R.id.btnXemAll);
    }
}
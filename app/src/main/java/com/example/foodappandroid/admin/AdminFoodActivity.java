package com.example.foodappandroid.admin;

import static com.example.foodappandroid.MainActivity.TB_FOOD;
import static com.example.foodappandroid.MainActivity.dbHelper;
import static com.example.foodappandroid.admin.AdminMainActivity.dbAdmin;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.foodappandroid.DetailFoodActivity;
import com.example.foodappandroid.ListFoodActivity;
import com.example.foodappandroid.MainActivity;
import com.example.foodappandroid.R;
import com.example.foodappandroid.adapter.FoodAdapter;
import com.example.foodappandroid.model.Food;
import com.example.foodappandroid.sqlite.DBHelper;

import java.util.ArrayList;

public class AdminFoodActivity extends AppCompatActivity {
    GridView gridFood;
    ArrayList<Food> list;
    FoodAdapter adapter = null;
    ImageView imgBack;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_food);
        gridFood = findViewById(R.id.grFood);
        imgBack = findViewById(R.id.imgBack);
        dbAdmin = new DBHelper(this);
        list = new ArrayList<>();
        adapter = new FoodAdapter(this, R.layout.row_food, list);
        gridFood.setAdapter(adapter);
        String sql_select = "select * from "+TB_FOOD;
        Cursor cs = dbAdmin.SelectData(sql_select);
        while (cs.moveToNext()){
            int foodid = cs.getInt(0);
            int categoryid = cs.getInt(1);
            String foodname = cs.getString(2);
            byte[] image = cs.getBlob(3);
            String video = cs.getString(4);
            String address = cs.getString(5);
            String tacgia = cs.getString(6);
            String congthuc = cs.getString(7);
            String motadai = cs.getString(8);
            Food food = new Food(foodid,categoryid,foodname,image,video,address,tacgia,congthuc,motadai);
            list.add(food);
        }
        adapter.notifyDataSetChanged();
        addAction();
    }
    private void addAction() {
        gridFood.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Food food = (Food) adapter.getItem(i);
                int foodid = food.getFoodID();
                System.out.println(foodid);
                Intent intent = new Intent(AdminFoodActivity.this, AdminDetailActivity.class);
                intent.putExtra("foodid",foodid);
                startActivity(intent);
            }
        });
        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1 = new Intent(AdminFoodActivity.this, AdminMainActivity.class);
                startActivity(intent1);
            }
        });
    }
}

package com.example.foodappandroid.admin;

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

import com.example.foodappandroid.R;
import com.example.foodappandroid.adapter.AccountAdapter;
import com.example.foodappandroid.model.User;
import com.example.foodappandroid.sqlite.DBHelper;

import java.util.ArrayList;

public class AdminAccountActivity extends AppCompatActivity {
    GridView gridAccount;
    ArrayList<User> userArrayList;
    AccountAdapter adapterUser = null;
    ImageView imgBack;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ativity_admin_account);
        dbAdmin = new DBHelper(this);

        gridAccount = findViewById(R.id.grAccount);
        imgBack = findViewById(R.id.imgBack);
        userArrayList = new ArrayList<>();
        adapterUser = new AccountAdapter(this, R.layout.row_account, userArrayList);
        gridAccount.setAdapter(adapterUser);
        String sql_select = "select * from user";
        Cursor cs = dbAdmin.SelectData(sql_select);
        while (cs.moveToNext()){
            int userid = cs.getInt(0);
            int roleID = cs.getInt(1);
            String fullName = cs.getString(2);
            String email = cs.getString(3);
            String password = cs.getString(4);
            String phone = cs.getString(5);
            String address = cs.getString(6);
            User user = new User(userid,roleID,fullName,email,password,phone,address);
            userArrayList.add(user);
        }
        adapterUser.notifyDataSetChanged();
        addAction();
    }
    private void addAction() {
       gridAccount.setOnItemClickListener(new AdapterView.OnItemClickListener() {
           @Override
           public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
               User user = (User) adapterUser.getItem(i);
               int userID = user.getAccountID();
               Intent intent = new Intent(AdminAccountActivity.this,UpdateAccountActivity.class);
               intent.putExtra("userID",userID);
               startActivity(intent);
           }
       });
        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1 = new Intent(AdminAccountActivity.this, AdminMainActivity.class);
                startActivity(intent1);
            }
        });
    }
}

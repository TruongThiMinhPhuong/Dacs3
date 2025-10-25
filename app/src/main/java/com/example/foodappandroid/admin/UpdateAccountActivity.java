package com.example.foodappandroid.admin;

import static com.example.foodappandroid.MainActivity.ADDRESS;
import static com.example.foodappandroid.MainActivity.ANH;
import static com.example.foodappandroid.MainActivity.CONGTHUC;
import static com.example.foodappandroid.MainActivity.FOODCATEGORYID;
import static com.example.foodappandroid.MainActivity.FOOD_NAME;
import static com.example.foodappandroid.MainActivity.MOTADAI;
import static com.example.foodappandroid.MainActivity.TACGIA;
import static com.example.foodappandroid.MainActivity.TB_FOOD;
import static com.example.foodappandroid.MainActivity.VIDEO;
import static com.example.foodappandroid.admin.AdminMainActivity.dbAdmin;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import com.example.foodappandroid.R;
import com.example.foodappandroid.sqlite.DBHelper;

public class UpdateAccountActivity extends AppCompatActivity {
    ImageView imgBack;
    TextView txtEmail,txtAddess,txtFullName,txtPhone;
    SwitchCompat swRole;
    Button btnSua;
    int userid,id,roleid;
    String fullname,email,password,phone,address;
    public static final String TB_USER="user";
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_account);
        dbAdmin = new DBHelper(this);
        mapping();
        Intent intent = getIntent();
        userid = intent.getIntExtra("userID",0);
        String sql_select = "select * from user where accountID ="+userid;
        Cursor cs = dbAdmin.SelectData(sql_select);
        while (cs.moveToNext()){
            id = cs.getInt(0);
            roleid = cs.getInt(1);
            switch (roleid){
                case 1:
                    swRole.setChecked(true);
                    break;
                case 2:
                    swRole.setChecked(false);
                    break;
            }
            fullname=cs.getString(2);
            email=cs.getString(3);
            password=cs.getString(4);
            phone=cs.getString(5);
            address = cs.getString(6);
        }
        txtFullName.setText(fullname);
        txtEmail.setText(email);
        txtPhone.setText(phone);
        txtAddess.setText(address);
        addAction();
    }

    public void addAction(){
        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(UpdateAccountActivity.this, AdminAccountActivity.class);
                startActivity(intent);
            }
        });

        btnSua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int account = updateAccount(String.valueOf(userid));
                if (account==1){
                    Toast.makeText(UpdateAccountActivity.this, "Thành công! Sửa quyền thành công", Toast.LENGTH_SHORT).show();
                } else Toast.makeText(UpdateAccountActivity.this, "Lỗi! Sửa không thành công", Toast.LENGTH_SHORT).show();
            }
        });
    }
    public int updateAccount(String accountID){
        if (swRole.isChecked()){
            roleid = 1;
        } else roleid = 2;
        ContentValues values = new ContentValues();
        values.put("roleID",roleid);
        values.put("fullName",fullname);
        values.put("email",email);
        values.put("password",password);
        values.put("phone",phone);
        values.put("address",address);
        if(dbAdmin.update(TB_USER,values,"accountID=?",new String[]{accountID})>0){
            return 1;
        }
        return -1;
    }

    public void mapping(){
        txtEmail = findViewById(R.id.txtEmail);
        txtFullName = findViewById(R.id.txtFullName);
        txtPhone = findViewById(R.id.txtPhone);
        txtAddess = findViewById(R.id.txtAddress);
        swRole = findViewById(R.id.swRole);
        btnSua = findViewById(R.id.btnSuaRole);
        imgBack = findViewById(R.id.imgBack);
    }
}

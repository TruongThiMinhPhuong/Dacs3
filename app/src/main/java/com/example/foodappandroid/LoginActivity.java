package com.example.foodappandroid;

import static com.example.foodappandroid.sqlite.DBHelper.TB_USER;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.foodappandroid.admin.AdminMainActivity;
import com.example.foodappandroid.sqlite.DBHelper;

public class LoginActivity extends AppCompatActivity {
TextView txtQuenPW,txtSignup;
Button btnLogin;
EditText txtUserName,txtPassword;
DBHelper dbHelper;
int roleID;
Intent intent;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        dbHelper = new DBHelper(this);
        mapping();
        addAction();
    }

    private void addAction() {
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Kiểm tra nguoiwfi dùng đã nhập tk và mk chưa
                String email = txtUserName.getText().toString();
                String password = txtPassword.getText().toString();
                if (TextUtils.isEmpty(email) ||TextUtils.isEmpty(password)){
                    Toast.makeText(LoginActivity.this, "Bạn chưa nhập thông tin!", Toast.LENGTH_SHORT).show();
                } else {
                    //Kiểm tra thông tin tk và mật khẩu đúng chưa
                    Boolean checkuserpass = dbHelper.checkUsernamePassword(email,password);
                    if (checkuserpass==true){
                        //Nếu đúng
                        Toast.makeText(LoginActivity.this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();
                        String user = txtUserName.getText().toString();
                        String sql_select = "select * from "+TB_USER+" where email= '"+user+"'";
                        Cursor cs = dbHelper.SelectData(sql_select);
                        while (cs.moveToNext()){
                            roleID = cs.getInt(1);}
                        if (roleID==1){
                            intent = new Intent(LoginActivity.this, AdminMainActivity.class);
                        }else {
                            intent = new Intent(LoginActivity.this, MainActivity.class);
                        }
                        intent.putExtra("user",user);
                        startActivity(intent);
                    }else Toast.makeText(LoginActivity.this, "Đăng nhập thất bại!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        txtSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginActivity.this,SignupActivity.class);
                startActivity(intent);
            }
        });

        txtQuenPW.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginActivity.this,LayLaiMKActivity.class);
                startActivity(intent);
            }
        });
    }

    private void mapping() {
        txtQuenPW = findViewById(R.id.txtQuenPW);
        txtUserName = findViewById(R.id.txtUsername);
        txtSignup = findViewById(R.id.txtSignup);
        txtPassword = findViewById(R.id.txtPassword);
        btnLogin = findViewById(R.id.btnLogin);
    }
}
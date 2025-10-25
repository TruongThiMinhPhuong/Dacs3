package com.example.foodappandroid;

import static com.example.foodappandroid.sqlite.DBHelper.TB_USER;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.foodappandroid.sqlite.DBHelper;

public class SignupActivity extends AppCompatActivity {
    EditText edtPass, edtConfirmPass;
    TextView txtEmail, txtFullName, txtPhone, txtDiaChi;
    Button btnDangKy;
    ImageView imgAvatar, imgAddAvatar;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);
        dbHelper = new DBHelper(this);

        mapping();
        addAction();
    }
    private void addAction() {
        btnDangKy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = txtEmail.getText().toString();
                String password = edtPass.getText().toString();
                String repassword = edtConfirmPass.getText().toString();
                //Kiểm tra người dùng nhập đủ thông tin chưa
                if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password) ||
                        TextUtils.isEmpty(txtFullName.getText().toString()) ||
                        TextUtils.isEmpty(txtDiaChi.getText().toString()) ||
                        TextUtils.isEmpty(txtPhone.getText().toString()) ||
                        TextUtils.isEmpty(repassword)) {
                    //Nếu chưa nhập thì hiển thị ra là chưa nhập đủ thông tin
                    Toast.makeText(SignupActivity.this, "Bạn chưa nhập đủ thông tin!", Toast.LENGTH_SHORT).show();
                } else {
                    //Kiểm tra mật khẩu nhập lại có giống mật khẩu không
                    if (password.equals(repassword)) {
                        Boolean checkEmail = dbHelper.checkUserName(email);
                        if (checkEmail == false) {
                            ContentValues values = new ContentValues();
                            values.put("roleID", 2);
                            values.put("fullName", txtFullName.getText().toString());
                            values.put("email", txtEmail.getText().toString());
                            values.put("password", edtPass.getText().toString());
                            values.put("phone", txtPhone.getText().toString());
                            values.put("address", txtDiaChi.getText().toString());
                            Boolean insertUser;
                            //Thực hiện insert user vào database
                            if (dbHelper.insert(TB_USER, null, values) > 0) {
                                insertUser = true;
                            } else insertUser = false;
                            if (insertUser == true) {
                                Toast.makeText(SignupActivity.this, "Đăng ký thành công", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                                startActivity(intent);
                            } else
                                Toast.makeText(SignupActivity.this, "Đăng ký thất bại", Toast.LENGTH_SHORT).show();
                        } else
                            Toast.makeText(SignupActivity.this, "Email này đã tồn tại", Toast.LENGTH_SHORT).show();
                    }else
                        Toast.makeText(SignupActivity.this, "Mật khẩu xác nhận chưa đúng", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void mapping() {
        txtEmail = findViewById(R.id.txtEmail);
        txtDiaChi = findViewById(R.id.txtAddress);
        txtFullName = findViewById(R.id.txtFullName);
        txtPhone = findViewById(R.id.txtPhone);
        edtPass = findViewById(R.id.edtPassWord);
        edtConfirmPass = findViewById(R.id.edtConfirmPassword);
        btnDangKy = findViewById(R.id.btnDangKy);
        imgAvatar = findViewById(R.id.imgAvatar);
        imgAddAvatar = findViewById(R.id.imgAddAvatar);
    }
}
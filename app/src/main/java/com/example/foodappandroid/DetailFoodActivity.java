package com.example.foodappandroid;

import static com.example.foodappandroid.MainActivity.TB_FOOD;
import static com.example.foodappandroid.MainActivity.dbHelper;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class DetailFoodActivity extends AppCompatActivity {
    int foodid;
    ImageView imgAnhFood,imgBack;
    TextView txtDanhMuc,txtTenMon,txtAddress,txtMoTa,txtLinkVideo,txtCongThuc;
    String linkVideo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_food);
        mapping();
        addAction();

        Intent intent = getIntent();
        foodid = intent.getIntExtra("foodid",0);
        String sql_select = "select * from "+TB_FOOD+" where foodid ="+foodid;
        Cursor cs = dbHelper.SelectData(sql_select);
        while (cs.moveToNext()){
            int id = cs.getInt(0);
            int categoryid = cs.getInt(1);
            switch (categoryid){
                case 1:
                    txtDanhMuc.setText("Đồ Uống");
                    break;
                case 2:
                    txtDanhMuc.setText("Món Thịt");
                    break;
                case 3:
                    txtDanhMuc.setText("Cơm");
                    break;
                case 4:
                    txtDanhMuc.setText("Salad");
                    break;
                case 5:
                    txtDanhMuc.setText("Món Cá");
                    break;
                case 6:
                    txtDanhMuc.setText("Món Nướng");
                    break;
            }
            txtTenMon.setText(cs.getString(2));
            byte[] image = cs.getBlob(3);
            Bitmap bitmap = BitmapFactory.decodeByteArray(image, 0, image.length);
            imgAnhFood.setImageBitmap(bitmap);
            txtLinkVideo.setText(cs.getString(4));
            linkVideo = cs.getString(4);
            txtAddress.setText(cs.getString(5));
            String tacgia = cs.getString(6);
            txtCongThuc.setText(cs.getString(7));
            txtMoTa.setText(cs.getString(8));
        }
    }

    private void addAction() {
        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1 = new Intent(DetailFoodActivity.this, MainActivity.class);
                startActivity(intent1);
            }
        });
        txtLinkVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (linkVideo !=null){
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse(linkVideo));
                    startActivity(intent);
                }
            }
        });
    }
    private void xacNhanXoa() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Cảnh báo");
//        builder.setIcon(R.drawable.warning);
        builder.setMessage("Bạn có thật sự muốn xóa món "+txtTenMon.getText().toString()+" không?");
        builder.setPositiveButton("Có", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = getIntent();
                int foodid = intent.getIntExtra("foodid",0);
                String id = String.valueOf(foodid);
                if(id!=""){
                    int i =deleteFood(id);
                    if (i==1){
                        Toast.makeText(DetailFoodActivity.this, "Xóa thành công", Toast.LENGTH_SHORT).show();
                        Intent intent1 = new Intent(DetailFoodActivity.this, ListFoodActivity.class);
                        startActivity(intent1);
                    } else Toast.makeText(DetailFoodActivity.this, "Xóa không thành công", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Không", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

            }
        });
        builder.show();
    }

    public int deleteFood(String foodid){
        if (dbHelper.delete(TB_FOOD,"foodid=?",new String[]{foodid})<0){
            return -1;
        }
        return 1;
    }

    private void mapping() {
        imgAnhFood = findViewById(R.id.imgAnhMon);
        imgBack = findViewById(R.id.imgBack);
        txtDanhMuc = findViewById(R.id.txtDanhMuc);
        txtTenMon = findViewById(R.id.txtTenMon);
        txtAddress = findViewById(R.id.txtAddress);
        txtMoTa = findViewById(R.id.txtMoTa);
        txtLinkVideo = findViewById(R.id.txtLinkVideo);
        txtCongThuc = findViewById(R.id.txtCongThuc);
    }
}
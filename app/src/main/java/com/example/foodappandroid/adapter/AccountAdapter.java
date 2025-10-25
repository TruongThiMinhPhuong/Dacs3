package com.example.foodappandroid.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.foodappandroid.R;
import com.example.foodappandroid.admin.AdminAccountActivity;
import com.example.foodappandroid.admin.UpdateAccountActivity;
import com.example.foodappandroid.model.User;

import java.util.ArrayList;

public class AccountAdapter extends BaseAdapter {
    private Context context;
    private  int layout;
    private ArrayList<User> userArrayList;

    public AccountAdapter(Context context, int layout, ArrayList<User> userArrayList) {
        this.context = context;
        this.layout = layout;
        this.userArrayList = userArrayList;
    }

    @Override
    public int getCount() {
        return userArrayList.size();
    }

    @Override
    public Object getItem(int i) {
        return userArrayList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        view = layoutInflater.inflate(layout,null);
        TextView txtFullName, txtEmail,txtRole;
        txtRole = view.findViewById(R.id.txtRole);
        txtFullName = view.findViewById(R.id.txtFullName);
        txtEmail = view.findViewById(R.id.txtEmail);
        User user = userArrayList.get(i);
        if (user.getRoleID()==1){
            txtRole.setText("Quyền: Admin");
        } else txtRole.setText("Quyền: Người dùng");
        txtFullName.setText(user.getFullName());
        txtEmail.setText("Email: "+user.getEmail());
        return view;
    }
}

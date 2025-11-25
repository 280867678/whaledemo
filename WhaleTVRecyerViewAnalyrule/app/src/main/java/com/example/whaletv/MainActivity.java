package com.example.whaletv;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.example.whaletv.ban.BannerActivity;
import com.example.whaletv.onlybanner.BanActivity;
import com.example.whaletv.r.RecycleActivity;
import com.example.whaletv.w.WActivity;
import com.example.whaletv.whaleBanner.WhaleTVBannerActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }




    public  void onClick(View v){
        switch (v.getId()){
            case R.id.button:
                startActivity(new Intent(this, WActivity.class));
                break;
            case R.id.button3:
                startActivity(new Intent(this, RecycleActivity.class));
                break;
            case R.id.button4:
                startActivity(new Intent(this, WhaleTVBannerActivity.class));
                break;

            case R.id.button5:
                startActivity(new Intent(this, BannerActivity.class));
                break;
            case R.id.button6:
                startActivity(new Intent(this, BanActivity.class));
                break;
            case R.id.bt7:
                startActivity(new Intent(this, BanModuleActivity.class));
                break;

        }

    }
}
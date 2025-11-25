package com.example.whaletv.activity;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.example.whaletv.APP;
import com.example.whaletv.MainActivity;
import com.example.whaletv.R;
import com.example.whaletv.bean.LocalInputParcel;
import com.example.whaletv.bean.VersionParcel;
import com.example.whaletv.bean.WebSourceIndexData;
import com.example.whaletv.encrypt.Jiemi;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.orhanobut.logger.Logger;

import java.util.ArrayList;
import java.util.List;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

//        new AlertDialog.Builder(this)
//                .setPositiveButton("授权", new MyPositiveButton())
//                .setNegativeButton("拒绝", new MyNegativeButton())
//                .setCancelable(false).setTitle("授权").setMessage("需要相应权限，APP才能继续运行.").show();

//        OkGo.<String>get("https://codeberg.org/grayindus/WhaleTV/raw/branch/master/config.json")
//                .execute(new StringCallback() {
//                    @Override
//                    public void onSuccess(Response<String> response) {
//                        final String str = response.body().toString();
////                Logger.e("data：", str);
//                        String data = Jiemi.str2Decrypt(str);
//                        VersionParcel versionParcel = (VersionParcel) JSON.parseObject(data, VersionParcel.class);
//                        new Handler(Looper.getMainLooper()).post(new Runnable() {
//                            @Override
//                            public void run() {
//                                if (versionParcel.getnType().equals("wforce")) {
//
//                                    AlertDialog create = new AlertDialog.Builder(getApplicationContext()).setTitle("通知").setMessage(versionParcel.getnContent()).setCancelable(!versionParcel.getnType().equals("wforce")).setPositiveButton(versionParcel.getnType().startsWith("wforce") ? "" : (versionParcel.getnType().startsWith("wdetail") || versionParcel.getnType().startsWith("http")) ? "详情" : "确定", (DialogInterface.OnClickListener) null).create();
//                                    create.show();
//                                    create.getButton(-1).setOnClickListener(new View.OnClickListener() {
//                                        @Override
//                                        public void onClick(View view) {
//                                            create.dismiss();
//                                        }
//                                    });
//                                }
//                            }
//                        });
//                    }
//                });


        OkGo.<String>get("https://codeberg.org/grayindus/WhaleTV/raw/branch/master/sourceIndex.json")
                .execute(new StringCallback() {
                    @Override
                    public void onSuccess(Response<String> response) {
                        final String str = response.body().toString();
//                Logger.e("data：", str);
                        String data = Jiemi.str2Decrypt(str);
                        Logger.i(data);
//                        LocalInputParcel localInputParcel = (LocalInputParcel) JSON.parseObject(data, LocalInputParcel.class);
                        List<WebSourceIndexData> parseArray = (List) JSON.parseObject(data, new TypeReference<ArrayList<WebSourceIndexData>>() {
                        });
                        APP.ListWebSourceIndexData = parseArray;


                    }
                });


        findViewById(R.id.tv_skip_view).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
            }
        });

    }

    public class MyPositiveButton implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
//            GActivity.this.Wwwwwwwwwwwww();
        }
    }

    public class MyNegativeButton implements DialogInterface.OnClickListener {


        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            System.exit(0);
        }
    }


}
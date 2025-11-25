package com.example.whale;

import android.app.Application;
import android.content.ContentProvider;
import android.content.Context;
import android.os.Build;

import com.example.whale.util.SPUtils;

import org.litepal.LitePal;

public class APP extends Application {
    public static String WEB_SOURCE_URL = "https://www.pianmas.com";
    public static Context mContext;
    @Override
    public void onCreate() {
        super.onCreate();
        LitePal.initialize(this);
        mContext = this;
        if (SPUtils.sp == null) {
            SPUtils.sp = this.getSharedPreferences("whaletv", 0);
        }
        if (SPUtils.editor == null) {
            SPUtils.editor = SPUtils.sp.edit();
        }
        if(SPUtils.sp.getString("cur_url_index","") != null && !SPUtils.sp.getString("cur_url_index","").equals("")){
            WEB_SOURCE_URL = SPUtils.sp.getString("cur_url_index","");
        }

    }
}

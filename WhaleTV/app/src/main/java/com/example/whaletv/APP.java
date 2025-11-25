package com.example.whaletv;

import android.app.Application;

import com.example.whaletv.bean.VersionParcel;
import com.example.whaletv.bean.WebSourceIndexData;

import java.util.ArrayList;
import java.util.List;

public class APP extends Application {
    public static VersionParcel versionParcel;
    public static List<WebSourceIndexData> ListWebSourceIndexData = new ArrayList<>();
    @Override
    public void onCreate() {
        super.onCreate();
    }
}

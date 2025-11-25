package com.example.whaletv.player;

import android.content.Context;


import com.example.whaletv.R;

import cn.jzvd.JzvdStd;

public class MyJzvdStd extends JzvdStd {
    public MyJzvdStd(Context context) {
        super(context);
    }

    @Override
    public int getLayoutId() {
        return 0;//R.layout.layout_my_jzvd_std;
    }
}

package com.example.banner.util;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.example.banner.R;


public class ImageLoader {

    public static void load(Context context, String url, ImageView imageView) {
        if (!TextUtils.isEmpty(url) && imageView != null) {

                Glide.with(context).load(url).thumbnail().thumbnail().thumbnail()
                        .placeholder(R.drawable.a274719a359e91b3ad567eeb268a2d3b)  //图片加载出来前，显示的图片
                        .error(R.drawable.bg_place_holder_horizontal_small)//图片加载失败后，显示的图片
                        .into(imageView);

        }
    }


}

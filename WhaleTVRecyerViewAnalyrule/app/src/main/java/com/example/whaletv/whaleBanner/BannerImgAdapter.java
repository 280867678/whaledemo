package com.example.whaletv.whaleBanner;


import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;

import java.util.ArrayList;
import java.util.List;


/* loaded from: classes2.dex */
public class BannerImgAdapter extends RecyclingPagerAdapter{
    public String Wwwwwwwwwwwwwwwwwwwwwwwwww = "NONE";
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww;
    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public List<IndexParcel> Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    public Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

    /* loaded from: classes2.dex */
    public static class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww {
        public FrameLayout Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        public ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;

        public Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        }


    }

    public BannerImgAdapter(Context context, List<IndexParcel> list) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww = context;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww = list == null ? new ArrayList() : new ArrayList(list);
        int size = list == null ? 0 : list.size();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww = size;
        if (size == 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww.add(new IndexParcel());
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww = false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<IndexParcel> list = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww;
        int size = list == null ? 0 : list.size();
        if (this.Wwwwwwwwwwwwwwwwwwwwwwwwwww) {
            return Integer.MAX_VALUE;
        }
        return size;
    }
}


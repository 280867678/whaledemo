package com.example.whaletv.bean;

import com.example.whaletv.R;
import com.qq.e.ads.nativ.NativeExpressADView;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;



/* loaded from: classes3.dex */
public class IndexParcel implements Serializable {
    public static final int[] TYPE_ARRAY_ICON = {R.drawable.ic_home_mark_2, R.drawable.ic_home_mark_4, R.drawable.ic_home_mark_7, R.drawable.ic_home_mark_8};
    public transient NativeExpressADView nativeExpressADView;
    public int type = 2;
    public String columnTitle = "";
    public int moreIcon = 0;
    public String wenUrl = "";
    public String columnLink = "";
    public List<VideoParcel> videoList = new ArrayList();
    public boolean isADPos = false;

    public String getColumnLink() {
        return this.columnLink;
    }

    public String getColumnTitle() {
        return this.columnTitle;
    }

    public int getMoreIcon() {
        return this.moreIcon;
    }

    public NativeExpressADView getNativeExpressADView() {
        return this.nativeExpressADView;
    }

    public int getType() {
        return this.type;
    }

    public List<VideoParcel> getVideoList() {
        return this.videoList;
    }

    public String getWenUrl() {
        return this.wenUrl;
    }

    public boolean isADPos() {
        return this.isADPos;
    }

    public void setADPos(boolean z) {
        this.isADPos = z;
    }

    public void setColumnLink(String str) {
        this.columnLink = str;
    }

    public void setColumnTitle(String str) {
        this.columnTitle = str;
    }

    public void setMoreIcon(int i) {
        this.moreIcon = i;
    }

    public void setNativeExpressADView(NativeExpressADView nativeExpressADView) {
        this.nativeExpressADView = nativeExpressADView;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setVideoList(List<VideoParcel> list) {
        this.videoList = list;
    }

    public void setWenUrl(String str) {
        this.wenUrl = str;
    }
}

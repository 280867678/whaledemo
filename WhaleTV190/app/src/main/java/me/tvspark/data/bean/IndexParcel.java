package me.tvspark.data.bean;

import com.qq.e.ads.nativ.NativeExpressADView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.R;

/* loaded from: classes.dex */
public class IndexParcel implements Serializable {
    public static final int[] TYPE_ARRAY = {2, 1, 3, 4};
    public static final int[] TYPE_ARRAY_ICON = {R.mipmap.ic_dianshiju, R.mipmap.ic_dianying, R.mipmap.ic_zongyi, R.mipmap.ic_dongman};
    public static final String[] TYPE_ARRAY_MORE = {"更多剧集", "更多电影", "更多综艺", "更多动漫"};
    public transient NativeExpressADView nativeExpressADView;
    private int type = 2;
    private String columnTitle = "";
    private String moreTitle = "";
    private int moreIcon = 0;
    private String columnLink = "";
    private List<VideoParcel> videoList = new ArrayList();
    public boolean isADPos = false;

    public NativeExpressADView getNativeExpressADView() {
        return this.nativeExpressADView;
    }

    public void setNativeExpressADView(NativeExpressADView nativeExpressADView) {
        this.nativeExpressADView = nativeExpressADView;
    }

    public boolean isADPos() {
        return this.isADPos;
    }

    public void setADPos(boolean z) {
        this.isADPos = z;
    }

    public int getMoreIcon() {
        return this.moreIcon;
    }

    public void setMoreIcon(int i) {
        this.moreIcon = i;
    }

    public String getMoreTitle() {
        return this.moreTitle;
    }

    public void setMoreTitle(String str) {
        this.moreTitle = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getColumnTitle() {
        return this.columnTitle;
    }

    public void setColumnTitle(String str) {
        this.columnTitle = str;
    }

    public String getColumnLink() {
        return this.columnLink;
    }

    public void setColumnLink(String str) {
        this.columnLink = str;
    }

    public List<VideoParcel> getVideoList() {
        return this.videoList;
    }

    public void setVideoList(List<VideoParcel> list) {
        this.videoList = list;
    }
}

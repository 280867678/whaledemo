package me.tvspark.data.sql;

import java.io.Serializable;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class VideoCollectData extends LitePalSupport implements Serializable {
    private String baseUrl;
    private String coverUrl;
    private String desc;
    private String imgReferer;
    private String siteName;
    private long timestamp;
    private String title;
    private String url;
    private int videoType;

    public VideoCollectData(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, long j) {
        this.title = "";
        this.baseUrl = "";
        this.siteName = "";
        this.coverUrl = "";
        this.desc = "";
        this.url = "";
        this.imgReferer = "none";
        this.videoType = 2;
        this.imgReferer = str2;
        this.title = str4;
        this.siteName = str3;
        this.baseUrl = str;
        this.coverUrl = str5;
        this.desc = str6;
        this.url = str7;
        this.videoType = i;
        this.timestamp = j;
    }

    public String getImgReferer() {
        return this.imgReferer;
    }

    public void setImgReferer(String str) {
        this.imgReferer = str;
    }

    public String getSiteName() {
        return this.siteName;
    }

    public void setSiteName(String str) {
        this.siteName = str;
    }

    public String getBaseUrl() {
        return this.baseUrl;
    }

    public void setBaseUrl(String str) {
        this.baseUrl = str;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public int getVideoType() {
        return this.videoType;
    }

    public void setVideoType(int i) {
        this.videoType = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}

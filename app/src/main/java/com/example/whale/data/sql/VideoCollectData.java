package com.example.whale.data.sql;

//import com.efs.sdk.base.Constants;

import org.litepal.crud.LitePalSupport;

import java.io.Serializable;

public class VideoCollectData extends LitePalSupport implements Serializable {
    public String baseUrl = "";
    public String coverUrl = "";
    public String desc = "";
    public String imgReferer = "none";
    public String siteName = "";
    public long timestamp;
    public String title = "";
    public String url = "";

    public VideoCollectData(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j) {
        this.imgReferer = str2;
        this.title = str4;
        this.siteName = str3;
        this.baseUrl = str;
        this.coverUrl = str5;
        this.desc = str6;
        this.url = str7;
        this.timestamp = j;
    }

    public VideoCollectData(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, long j) {
        this.imgReferer = str2;
        this.title = str4;
        this.siteName = str3;
        this.baseUrl = str;
        this.coverUrl = str5;
        this.desc = str6;
        this.url = str7;
//        this.videoType = i;
        this.timestamp = j;
    }


    public String getBaseUrl() {
        return this.baseUrl;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getImgReferer() {
        return this.imgReferer;
    }

    public String getSiteName() {
        return this.siteName;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public void setBaseUrl(String str) {
        this.baseUrl = str;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setImgReferer(String str) {
        this.imgReferer = str;
    }

    public void setSiteName(String str) {
        this.siteName = str;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}

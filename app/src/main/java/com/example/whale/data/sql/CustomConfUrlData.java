package com.example.whale.data.sql;

import org.litepal.crud.LitePalSupport;

import java.io.Serializable;

public class CustomConfUrlData extends LitePalSupport implements Serializable {
    public String categoryUrl = "";
    public String downloadUrl = "";
    public String indexUrl = "";
    public String liveUrl = "";
    public String seasonUrl = "";
    public String versionUrl = "";

    public String getCategoryUrl() {
        return this.categoryUrl;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getIndexUrl() {
        return this.indexUrl;
    }

    public String getLiveUrl() {
        return this.liveUrl;
    }

    public String getSeasonUrl() {
        return this.seasonUrl;
    }

    public String getVersionUrl() {
        return this.versionUrl;
    }

    public void setCategoryUrl(String str) {
        this.categoryUrl = str;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setIndexUrl(String str) {
        this.indexUrl = str;
    }

    public void setLiveUrl(String str) {
        this.liveUrl = str;
    }

    public void setSeasonUrl(String str) {
        this.seasonUrl = str;
    }

    public void setVersionUrl(String str) {
        this.versionUrl = str;
    }
}

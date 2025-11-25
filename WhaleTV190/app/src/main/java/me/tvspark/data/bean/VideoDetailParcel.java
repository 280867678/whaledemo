package me.tvspark.data.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class VideoDetailParcel implements Serializable {
    private String title = "";
    private String coverUrl = "";
    private String desc = "";
    private List<String> tvsList = new ArrayList();
    private List<ChanelParcel> chanelList = new ArrayList();
    private List<GenreParcel> downloadList = new ArrayList();

    public List<GenreParcel> getDownloadList() {
        return this.downloadList;
    }

    public void setDownloadList(List<GenreParcel> list) {
        this.downloadList = list;
    }

    public List<String> getTvsList() {
        return this.tvsList;
    }

    public void setTvsList(List<String> list) {
        this.tvsList = list;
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

    public List<ChanelParcel> getChanelList() {
        return this.chanelList;
    }

    public void setChanelList(List<ChanelParcel> list) {
        this.chanelList = list;
    }
}

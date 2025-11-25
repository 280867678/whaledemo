package me.tvspark.data.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class LiveParcel implements Serializable {
    private String chanelName = "";
    private String chanelUrl = "";
    private List<LiveParcel> episodeList = new ArrayList();

    public List<LiveParcel> getEpisodeList() {
        return this.episodeList;
    }

    public void setEpisodeList(List<LiveParcel> list) {
        this.episodeList = list;
    }

    public String getChanelName() {
        return this.chanelName;
    }

    public void setChanelName(String str) {
        this.chanelName = str;
    }

    public String getChanelUrl() {
        return this.chanelUrl;
    }

    public void setChanelUrl(String str) {
        this.chanelUrl = str;
    }
}

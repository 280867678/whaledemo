package me.tvspark.data.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.R;

/* loaded from: classes.dex */
public class ChanelParcel implements Serializable {
    private String chanel = "";
    private int icon = R.mipmap.ic_baiduyun;
    private List<EpisodeParcel> episodeList = new ArrayList();

    public int getIcon() {
        return this.icon;
    }

    public void setIcon(int i) {
        this.icon = i;
    }

    public String getChanel() {
        return this.chanel;
    }

    public void setChanel(String str) {
        this.chanel = str;
    }

    public List<EpisodeParcel> getEpisodeList() {
        return this.episodeList;
    }

    public void setEpisodeList(List<EpisodeParcel> list) {
        this.episodeList = list;
    }
}

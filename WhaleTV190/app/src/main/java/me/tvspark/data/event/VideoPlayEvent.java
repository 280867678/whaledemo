package me.tvspark.data.event;

import java.io.Serializable;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class VideoPlayEvent extends LitePalSupport implements Serializable {
    private String detailUrl;
    private String episodeNum;
    private String episodeUrl;
    private int position;

    public VideoPlayEvent(String str, String str2, String str3, int i) {
        this.episodeNum = "";
        this.episodeUrl = "";
        this.detailUrl = "";
        this.position = -1;
        this.detailUrl = str;
        this.episodeNum = str2;
        this.episodeUrl = str3;
        this.position = i;
    }

    public String getDetailUrl() {
        return this.detailUrl;
    }

    public void setDetailUrl(String str) {
        this.detailUrl = str;
    }

    public String getEpisodeNum() {
        return this.episodeNum;
    }

    public void setEpisodeNum(String str) {
        this.episodeNum = str;
    }

    public String getEpisodeUrl() {
        return this.episodeUrl;
    }

    public void setEpisodeUrl(String str) {
        this.episodeUrl = str;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }
}

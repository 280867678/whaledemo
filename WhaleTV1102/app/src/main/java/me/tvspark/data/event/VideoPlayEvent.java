package me.tvspark.data.event;

import org.litepal.crud.LitePalSupport;

import java.io.Serializable;

public class VideoPlayEvent extends LitePalSupport implements Serializable {
    public String detailUrl = "";
    public String episodeNum = "";
    public String episodeUrl = "";
    public int position = -1;

    public VideoPlayEvent(String str, String str2, String str3, int i) {
        this.detailUrl = str;
        this.episodeNum = str2;
        this.episodeUrl = str3;
        this.position = i;
    }

    public String getDetailUrl() {
        return this.detailUrl;
    }

    public String getEpisodeNum() {
        return this.episodeNum;
    }

    public String getEpisodeUrl() {
        return this.episodeUrl;
    }

    public int getPosition() {
        return this.position;
    }

    public void setDetailUrl(String str) {
        this.detailUrl = str;
    }

    public void setEpisodeNum(String str) {
        this.episodeNum = str;
    }

    public void setEpisodeUrl(String str) {
        this.episodeUrl = str;
    }

    public void setPosition(int i) {
        this.position = i;
    }
}

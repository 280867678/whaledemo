package me.tvspark.data.sql;

import java.io.Serializable;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class VideoPlayPosData extends LitePalSupport implements Serializable {
    private String episodeNum;
    private String episodeUrl;
    private long quitTime;
    private String videoSrc;
    private String videoTitle;

    public VideoPlayPosData(String str, String str2, String str3, String str4, long j) {
        this.episodeUrl = "";
        this.videoSrc = "";
        this.videoTitle = "";
        this.episodeNum = "";
        this.quitTime = 0L;
        this.episodeUrl = str;
        this.videoSrc = str2;
        this.videoTitle = str3;
        this.episodeNum = str4;
        this.quitTime = j;
    }

    public String getEpisodeUrl() {
        return this.episodeUrl;
    }

    public void setEpisodeUrl(String str) {
        this.episodeUrl = str;
    }

    public String getVideoSrc() {
        return this.videoSrc;
    }

    public void setVideoSrc(String str) {
        this.videoSrc = str;
    }

    public String getVideoTitle() {
        return this.videoTitle;
    }

    public void setVideoTitle(String str) {
        this.videoTitle = str;
    }

    public String getEpisodeNum() {
        return this.episodeNum;
    }

    public void setEpisodeNum(String str) {
        this.episodeNum = str;
    }

    public long getQuitTime() {
        return this.quitTime;
    }

    public void setQuitTime(long j) {
        this.quitTime = j;
    }
}

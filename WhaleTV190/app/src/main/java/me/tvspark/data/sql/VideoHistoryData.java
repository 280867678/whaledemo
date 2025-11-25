package me.tvspark.data.sql;

import java.io.Serializable;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class VideoHistoryData extends LitePalSupport implements Serializable {
    private String baseUrl;
    private String coverUrl;
    private String desc;
    private String detailUrl;
    private String episodeUrl;
    private String imgReferer;
    private String lastEpisode;
    private String siteName;
    private long timestamp;
    private String title;
    private int videoType;

    public VideoHistoryData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, long j) {
        this.title = "";
        this.siteName = "";
        this.baseUrl = "";
        this.coverUrl = "";
        this.desc = "";
        this.detailUrl = "";
        this.episodeUrl = "";
        this.lastEpisode = "";
        this.imgReferer = "none";
        this.videoType = 2;
        this.title = str4;
        this.imgReferer = str2;
        this.siteName = str3;
        this.baseUrl = str;
        this.coverUrl = str5;
        this.desc = str6;
        this.detailUrl = str7;
        this.episodeUrl = str8;
        this.videoType = i;
        this.lastEpisode = str9;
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

    public String getDetailUrl() {
        return this.detailUrl;
    }

    public void setDetailUrl(String str) {
        this.detailUrl = str;
    }

    public String getEpisodeUrl() {
        return this.episodeUrl;
    }

    public void setEpisodeUrl(String str) {
        this.episodeUrl = str;
    }

    public String getLastEpisode() {
        return this.lastEpisode;
    }

    public void setLastEpisode(String str) {
        this.lastEpisode = str;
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
}

package com.example.whaletv.whaleBanner;

public class Banbean {
    public String coverUrl;

    public String link;

    public String title;


    public Banbean() {
    }

    public Banbean(String str, String str2,String str3) {
        this.coverUrl = str;
        this.link = str2;
        this.title = str3;
    }

    public String getCoverUrl() {
        return coverUrl;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}

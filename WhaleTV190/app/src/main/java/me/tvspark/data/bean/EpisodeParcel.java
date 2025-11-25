package me.tvspark.data.bean;

import java.io.Serializable;

/* loaded from: classes.dex */
public class EpisodeParcel implements Serializable {
    private String count = "00";
    private String link = "";

    public String getCount() {
        return this.count;
    }

    public void setCount(String str) {
        this.count = str;
    }

    public String getLink() {
        return this.link;
    }

    public void setLink(String str) {
        this.link = str;
    }
}

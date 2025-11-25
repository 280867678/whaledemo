package me.tvspark.data.bean;

import java.io.Serializable;

/* loaded from: classes.dex */
public class GenreParcel implements Serializable {
    private boolean isAppLine;
    private String link;
    private String name;

    public GenreParcel() {
        this.name = "";
        this.link = "";
        this.isAppLine = false;
    }

    public GenreParcel(String str, String str2) {
        this.name = "";
        this.link = "";
        this.isAppLine = false;
        this.name = str;
        this.link = str2;
    }

    public boolean isAppLine() {
        return this.isAppLine;
    }

    public void setAppLine(boolean z) {
        this.isAppLine = z;
    }

    public String getLink() {
        return this.link;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }
}

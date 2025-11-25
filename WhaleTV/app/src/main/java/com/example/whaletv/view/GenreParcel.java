package com.example.whaletv.view;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class GenreParcel implements Serializable {
    public int appVer;
    public boolean isAppLine;
    public boolean isCustom;
    public String link;
    public String name;

    public GenreParcel() {
        this.name = "";
        this.link = "";
        this.isAppLine = false;
        this.isCustom = false;
    }

    public GenreParcel(String str, String str2, int i, boolean z) {
        this.name = "";
        this.link = "";
        this.isAppLine = false;
        this.isCustom = false;
        this.name = str;
        this.link = str2;
        this.appVer = i;
        this.isCustom = z;
    }

    public int getAppVer() {
        return this.appVer;
    }

    public String getLink() {
        return this.link;
    }

    public String getName() {
        return this.name;
    }

    public boolean isAppLine() {
        return this.isAppLine;
    }

    public boolean isCustom() {
        return this.isCustom;
    }

    public void setAppLine(boolean z) {
        this.isAppLine = z;
    }

    public void setAppVer(int i) {
        this.appVer = i;
    }

    public void setCustom(boolean z) {
        this.isCustom = z;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}

package me.tvspark.data.bean;

import java.io.Serializable;

/* loaded from: classes.dex */
public class AppRecParcel implements Serializable {
    private String title = "";
    private String icon = "";
    private String desc = "";
    private String webUrl = "";

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }
}

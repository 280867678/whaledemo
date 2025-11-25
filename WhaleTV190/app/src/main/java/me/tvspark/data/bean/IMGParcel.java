package me.tvspark.data.bean;

import java.io.Serializable;

/* loaded from: classes.dex */
public class IMGParcel implements Serializable {
    private String thumbnailUrl = "";
    private String imageUrl = "";
    private boolean isADPos = false;

    public boolean isADPos() {
        return this.isADPos;
    }

    public void setADPos(boolean z) {
        this.isADPos = z;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public void setThumbnailUrl(String str) {
        this.thumbnailUrl = str;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }
}

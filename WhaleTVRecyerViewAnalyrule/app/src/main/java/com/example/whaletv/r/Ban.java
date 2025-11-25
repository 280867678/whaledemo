package com.example.whaletv.r;

/* loaded from: classes2.dex */
public class Ban {
    private String content;
    private String href;
    private String imgUrl;
    private String title;

    public Ban() {
    }

    public Ban(String str, String str2) {
        this.imgUrl = str;
        this.href = str2;
    }

    public Ban(String str, String str2,String str3) {
        this.imgUrl = str;
        this.href = str2;
        this.title = str3;
    }


    public String getTitle() {
        return this.title;
    }

    public Ban setTitle(String str) {
        this.title = str;
        return this;
    }

    public String getContent() {
        return this.content;
    }

    public Ban setContent(String str) {
        this.content = str;
        return this;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public Ban setImgUrl(String str) {
        this.imgUrl = str;
        return this;
    }

    public String getHref() {
        return this.href;
    }

    public Ban setHref(String str) {
        this.href = str;
        return this;
    }
}

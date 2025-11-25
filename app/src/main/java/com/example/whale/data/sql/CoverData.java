package com.example.whale.data.sql;

import org.litepal.crud.LitePalSupport;

import java.io.Serializable;

public class CoverData extends LitePalSupport implements Serializable {
    public String coverUrl = "";
    public String dirName = "";

    public CoverData(String str, String str2) {
        this.dirName = str;
        this.coverUrl = str2;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public String getDirName() {
        return this.dirName;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public void setDirName(String str) {
        this.dirName = str;
    }
}

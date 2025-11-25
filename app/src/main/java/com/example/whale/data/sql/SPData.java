package com.example.whale.data.sql;

import org.litepal.crud.LitePalSupport;

import java.io.Serializable;

public class SPData extends LitePalSupport implements Serializable{
    public String blockWordJson = "";
    public String searchHistory = "";

    public String getBlockWordJson() {
        return this.blockWordJson;
    }

    public String getSearchHistory() {
        return this.searchHistory;
    }

    public void setBlockWordJson(String str) {
        this.blockWordJson = str;
    }

    public void setSearchHistory(String str) {
        this.searchHistory = str;
    }
}

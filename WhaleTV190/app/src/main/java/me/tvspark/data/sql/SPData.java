package me.tvspark.data.sql;

import java.io.Serializable;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class SPData extends LitePalSupport implements Serializable {
    private String searchHistory = "";
    private String blockWordJson = "";

    public String getSearchHistory() {
        return this.searchHistory;
    }

    public void setSearchHistory(String str) {
        this.searchHistory = str;
    }

    public String getBlockWordJson() {
        return this.blockWordJson;
    }

    public void setBlockWordJson(String str) {
        this.blockWordJson = str;
    }
}

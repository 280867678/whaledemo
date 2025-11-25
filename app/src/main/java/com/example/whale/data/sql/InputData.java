package com.example.whale.data.sql;

import org.litepal.crud.LitePalSupport;

import java.io.Serializable;

public class InputData extends LitePalSupport implements Serializable, Cloneable {
    public WebSourceCategoryData category;
    public WebSourceIndexData index;
    public WebSourceSeasonData season;

    public WebSourceCategoryData getCategory() {
        return this.category;
    }

    public WebSourceIndexData getIndex() {
        return this.index;
    }

    public WebSourceSeasonData getSeason() {
        return this.season;
    }

    public void setCategory(WebSourceCategoryData webSourceCategoryData) {
        this.category = webSourceCategoryData;
    }

    public void setIndex(WebSourceIndexData webSourceIndexData) {
        this.index = webSourceIndexData;
    }

    public void setSeason(WebSourceSeasonData webSourceSeasonData) {
        this.season = webSourceSeasonData;
    }
}

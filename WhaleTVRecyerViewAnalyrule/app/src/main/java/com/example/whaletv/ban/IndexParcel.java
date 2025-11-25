package com.example.whaletv.ban;

import com.example.whaletv.R;

import java.util.List;

public class IndexParcel {
    public static final int[] TYPE_ARRAY_ICON = {R.drawable.ic_home_mark_2, R.drawable.ic_home_mark_4, R.drawable.ic_home_mark_7, R.drawable.ic_home_mark_8};
    public int type = 2;
    public String columnTitle = "";
    public int moreIcon = 0;
    public String wenUrl = "";
    public String columnLink = "";
    public String actor;

    public List<IndexParcel> getListBan() {
        return listBan;
    }

    public void setListBan(List<IndexParcel> listBan) {
        this.listBan = listBan;
    }

    private List<IndexParcel> listBan;

    public String getActor() {
        return actor;
    }

    public void setActor(String actor) {
        this.actor = actor;
    }

    public String coverUrl;
    public String link;
    public String title;

    public IndexParcel(int type, String ruleIndexOtherCover, String  link, String title){
        this.type = type;
        this.coverUrl = ruleIndexOtherCover;
        this.link = link;
        this.title = title;
    }
    public IndexParcel(){

    }

    public String getCoverUrl() {
        return coverUrl;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public static int[] getTypeArrayIcon() {
        return TYPE_ARRAY_ICON;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getColumnTitle() {
        return columnTitle;
    }

    public void setColumnTitle(String columnTitle) {
        this.columnTitle = columnTitle;
    }

    public int getMoreIcon() {
        return moreIcon;
    }

    public void setMoreIcon(int moreIcon) {
        this.moreIcon = moreIcon;
    }

    public String getWenUrl() {
        return wenUrl;
    }

    public void setWenUrl(String wenUrl) {
        this.wenUrl = wenUrl;
    }

    public String getColumnLink() {
        return columnLink;
    }

    public void setColumnLink(String columnLink) {
        this.columnLink = columnLink;
    }
}

package com.example.whale.data.bean;




public class Home  {
    private String contentLabel;
    private String contentLink;
    private String contentName;
    private String contentPic;
    private String title;
    private int titleIcon;
    private String titleLink;
    private int type;

    public int getMoreIcon() {
        return moreIcon;
    }

    public void setMoreIcon(int moreIcon) {
        this.moreIcon = moreIcon;
    }

    public int moreIcon = 0;

    public Home() {
    }

    public Home(int i, String str, String str2) {
        this.titleIcon = i;
        this.title = str;
        this.titleLink = str2;
    }


    public Home(String str, String str2, String str3, String str4) {
        this.contentLink = str;
        this.contentName = str2;
        this.contentPic = str3;
        this.contentLabel = str4;
        this.type = 1;
    }

    public String getTitle() {
        return this.title;
    }

    public Home setTitle(String str) {
        this.title = str;
        return this;
    }

    public String getTitleLink() {
        return this.titleLink;
    }

    public Home setTitleLink(String str) {
        this.titleLink = str;
        return this;
    }

    public int getTitleIcon() {
        return this.titleIcon;
    }

    public Home setTitleIcon(int i) {
        this.titleIcon = i;
        return this;
    }

    public String getContentLink() {
        return this.contentLink;
    }

    public Home setContentLink(String str) {
        this.contentLink = str;
        return this;
    }

    public String getContentName() {
        return this.contentName;
    }

    public Home setContentName(String str) {
        this.contentName = str;
        return this;
    }

    public String getContentPic() {
        return this.contentPic;
    }

    public Home setContentPic(String str) {
        this.contentPic = str;
        return this;
    }

    public String getContentLabel() {
        return this.contentLabel;
    }

    public Home setContentLabel(String str) {
        this.contentLabel = str;
        return this;
    }

    public int getType() {
        return this.type;
    }

    public Home setType(int i) {
        this.type = i;
        return this;
    }

    public boolean isHeader() {
        return getType() == 0;
    }


    public int getItemType() {
        return this.type;
    }
}

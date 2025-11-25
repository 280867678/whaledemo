package com.example.whale.data.sql;

import android.os.Parcel;
import android.os.Parcelable;

import org.litepal.crud.LitePalSupport;

/* loaded from: classes3.dex */
public class WebSourceRankData extends LitePalSupport implements Cloneable, Parcelable {
    public static final Creator<WebSourceRankData> CREATOR = new Creator<WebSourceRankData>() { // from class: me.tvspark.data.sql.WebSourceRankData.1
        @Override // android.os.Parcelable.Creator
        public WebSourceRankData createFromParcel(Parcel parcel) {
            return new WebSourceRankData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public WebSourceRankData[] newArray(int i) {
            return new WebSourceRankData[i];
        }
    };
    public String animRankTitle;
    public String animRankUrl;
    public String artRankTitle;
    public String artRankUrl;
    public String baseUrlRank;
    public String imgRefererRank;
    public String movieRankTitle;
    public String movieRankUrl;
    public String rankHtmlCharset;
    public String ruleRankList;
    public String ruleVideoRankCover;
    public String ruleVideoRankCoverPrefix;
    public String ruleVideoRankDesc1;
    public String ruleVideoRankDesc2;
    public String ruleVideoRankScore;
    public String ruleVideoRankTitle;
    public String tvRankTitle;
    public String tvRankUrl;
    public String userAgentRank;
    public int version;

    public WebSourceRankData() {
        this.rankHtmlCharset = "";
        this.imgRefererRank = "";
        this.baseUrlRank = "";
        this.userAgentRank = "";
        this.tvRankTitle = "";
        this.tvRankUrl = "";
        this.movieRankTitle = "";
        this.movieRankUrl = "";
        this.artRankTitle = "";
        this.artRankUrl = "";
        this.animRankTitle = "";
        this.animRankUrl = "";
        this.ruleRankList = "";
        this.ruleVideoRankTitle = "";
        this.ruleVideoRankCover = "";
        this.ruleVideoRankCoverPrefix = "";
        this.ruleVideoRankScore = "";
        this.ruleVideoRankDesc1 = "";
        this.ruleVideoRankDesc2 = "";
    }

    public WebSourceRankData(Parcel parcel) {
        this.rankHtmlCharset = "";
        this.imgRefererRank = "";
        this.baseUrlRank = "";
        this.userAgentRank = "";
        this.tvRankTitle = "";
        this.tvRankUrl = "";
        this.movieRankTitle = "";
        this.movieRankUrl = "";
        this.artRankTitle = "";
        this.artRankUrl = "";
        this.animRankTitle = "";
        this.animRankUrl = "";
        this.ruleRankList = "";
        this.ruleVideoRankTitle = "";
        this.ruleVideoRankCover = "";
        this.ruleVideoRankCoverPrefix = "";
        this.ruleVideoRankScore = "";
        this.ruleVideoRankDesc1 = "";
        this.ruleVideoRankDesc2 = "";
        this.version = parcel.readInt();
        this.rankHtmlCharset = parcel.readString();
        this.imgRefererRank = parcel.readString();
        this.baseUrlRank = parcel.readString();
        this.userAgentRank = parcel.readString();
        this.tvRankTitle = parcel.readString();
        this.tvRankUrl = parcel.readString();
        this.movieRankTitle = parcel.readString();
        this.movieRankUrl = parcel.readString();
        this.artRankTitle = parcel.readString();
        this.artRankUrl = parcel.readString();
        this.animRankTitle = parcel.readString();
        this.animRankUrl = parcel.readString();
        this.ruleRankList = parcel.readString();
        this.ruleVideoRankTitle = parcel.readString();
        this.ruleVideoRankCover = parcel.readString();
        this.ruleVideoRankCoverPrefix = parcel.readString();
        this.ruleVideoRankScore = parcel.readString();
        this.ruleVideoRankDesc1 = parcel.readString();
        this.ruleVideoRankDesc2 = parcel.readString();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAnimRankTitle() {
        return this.animRankTitle;
    }

    public String getAnimRankUrl() {
        return this.animRankUrl;
    }

    public String getArtRankTitle() {
        return this.artRankTitle;
    }

    public String getArtRankUrl() {
        return this.artRankUrl;
    }

    public String getBaseUrlRank() {
        return this.baseUrlRank;
    }

    public String getImgRefererRank() {
        return this.imgRefererRank;
    }

    public String getMovieRankTitle() {
        return this.movieRankTitle;
    }

    public String getMovieRankUrl() {
        return this.movieRankUrl;
    }

    public String getRankHtmlCharset() {
        return this.rankHtmlCharset;
    }

    public String getRuleRankList() {
        return this.ruleRankList;
    }

    public String getRuleVideoRankCover() {
        return this.ruleVideoRankCover;
    }

    public String getRuleVideoRankCoverPrefix() {
        return this.ruleVideoRankCoverPrefix;
    }

    public String getRuleVideoRankDesc1() {
        return this.ruleVideoRankDesc1;
    }

    public String getRuleVideoRankDesc2() {
        return this.ruleVideoRankDesc2;
    }

    public String getRuleVideoRankScore() {
        return this.ruleVideoRankScore;
    }

    public String getRuleVideoRankTitle() {
        return this.ruleVideoRankTitle;
    }

    public String getTvRankTitle() {
        return this.tvRankTitle;
    }

    public String getTvRankUrl() {
        return this.tvRankUrl;
    }

    public String getUserAgentRank() {
        return this.userAgentRank;
    }

    public int getVersion() {
        return this.version;
    }

    public void setAnimRankTitle(String str) {
        this.animRankTitle = str;
    }

    public void setAnimRankUrl(String str) {
        this.animRankUrl = str;
    }

    public void setArtRankTitle(String str) {
        this.artRankTitle = str;
    }

    public void setArtRankUrl(String str) {
        this.artRankUrl = str;
    }

    public void setBaseUrlRank(String str) {
        this.baseUrlRank = str;
    }

    public void setImgRefererRank(String str) {
        this.imgRefererRank = str;
    }

    public void setMovieRankTitle(String str) {
        this.movieRankTitle = str;
    }

    public void setMovieRankUrl(String str) {
        this.movieRankUrl = str;
    }

    public void setRankHtmlCharset(String str) {
        this.rankHtmlCharset = str;
    }

    public void setRuleRankList(String str) {
        this.ruleRankList = str;
    }

    public void setRuleVideoRankCover(String str) {
        this.ruleVideoRankCover = str;
    }

    public void setRuleVideoRankCoverPrefix(String str) {
        this.ruleVideoRankCoverPrefix = str;
    }

    public void setRuleVideoRankDesc1(String str) {
        this.ruleVideoRankDesc1 = str;
    }

    public void setRuleVideoRankDesc2(String str) {
        this.ruleVideoRankDesc2 = str;
    }

    public void setRuleVideoRankScore(String str) {
        this.ruleVideoRankScore = str;
    }

    public void setRuleVideoRankTitle(String str) {
        this.ruleVideoRankTitle = str;
    }

    public void setTvRankTitle(String str) {
        this.tvRankTitle = str;
    }

    public void setTvRankUrl(String str) {
        this.tvRankUrl = str;
    }

    public void setUserAgentRank(String str) {
        this.userAgentRank = str;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.version);
        parcel.writeString(this.rankHtmlCharset);
        parcel.writeString(this.imgRefererRank);
        parcel.writeString(this.baseUrlRank);
        parcel.writeString(this.userAgentRank);
        parcel.writeString(this.tvRankTitle);
        parcel.writeString(this.tvRankUrl);
        parcel.writeString(this.movieRankTitle);
        parcel.writeString(this.movieRankUrl);
        parcel.writeString(this.artRankTitle);
        parcel.writeString(this.artRankUrl);
        parcel.writeString(this.animRankTitle);
        parcel.writeString(this.animRankUrl);
        parcel.writeString(this.ruleRankList);
        parcel.writeString(this.ruleVideoRankTitle);
        parcel.writeString(this.ruleVideoRankCover);
        parcel.writeString(this.ruleVideoRankCoverPrefix);
        parcel.writeString(this.ruleVideoRankScore);
        parcel.writeString(this.ruleVideoRankDesc1);
        parcel.writeString(this.ruleVideoRankDesc2);
    }
}

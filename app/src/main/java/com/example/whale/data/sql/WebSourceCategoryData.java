package com.example.whale.data.sql;

//import com.efs.sdk.base.Constants;

import org.litepal.crud.LitePalSupport;

import java.io.Serializable;

public class WebSourceCategoryData extends LitePalSupport implements Serializable, Cloneable {
    public String httpUserAgent;
    public String imgReferer = "none";
    public boolean isCustom;
    public String jsonAnimId = "[]";
    public String jsonAnimName = "[]";
    public String jsonAreaName = "[]";
    public String jsonAreaNameId = "[]";
    public String jsonArtId = "[]";
    public String jsonArtName = "[]";
    public String jsonMovieId = "[]";
    public String jsonMovieName = "[]";
    public String jsonNewestId1 = "[]";
    public String jsonNewestId2 = "[]";
    public String jsonNewestName = "[]";
    public String jsonNewestType = "[]";
    public String jsonTVId = "[]";
    public String jsonTVName = "[]";
    public String jsonYearName = "[]";
    public String jsonYearNameId = "[]";
    public String ruleVideoActor = "";
    public String ruleVideoCover = "";
    public String ruleVideoLink = "";
    public String ruleVideoList = "";
    public String ruleVideoNumber = "";
    public String ruleVideoTitle = "";
    public int serialNumber;
    public boolean silentWeb;
    public boolean useWebViewReq;
    public int version;
    public String videoCoverPrefix = "";
    public String videoLinkPrefix = "";
    public String webAnimUrlCommon = "";
    public String webAnimUrlP1 = "";
    public String webAnimUrlSpecial = "";
    public String webArtUrlCommon = "";
    public String webArtUrlP1 = "";
    public String webArtUrlSpecial = "";
    public String webMovieUrlCommon = "";
    public String webMovieUrlP1 = "";
    public String webMovieUrlSpecial = "";
    public String webNewestUrlCommon = "";
    public String webNewestUrlP1 = "";
    public String webSourceBaseUrl = "";
    public String webSourceSiteName = "";
    public String webTVUrlCommon = "";
    public String webTVUrlP1 = "";
    public String webTVUrlSpecial = "";

    @Override // java.lang.Object
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public String getHttpUserAgent() {
        return this.httpUserAgent;
    }

    public String getImgReferer() {
        return this.imgReferer;
    }

    public String getJsonAnimId() {
        return this.jsonAnimId;
    }

    public String getJsonAnimName() {
        return this.jsonAnimName;
    }

    public String getJsonAreaName() {
        return this.jsonAreaName;
    }

    public String getJsonAreaNameId() {
        return this.jsonAreaNameId;
    }

    public String getJsonArtId() {
        return this.jsonArtId;
    }

    public String getJsonArtName() {
        return this.jsonArtName;
    }

    public String getJsonMovieId() {
        return this.jsonMovieId;
    }

    public String getJsonMovieName() {
        return this.jsonMovieName;
    }

    public String getJsonNewestId1() {
        return this.jsonNewestId1;
    }

    public String getJsonNewestId2() {
        return this.jsonNewestId2;
    }

    public String getJsonNewestName() {
        return this.jsonNewestName;
    }

    public String getJsonNewestType() {
        return this.jsonNewestType;
    }

    public String getJsonTVId() {
        return this.jsonTVId;
    }

    public String getJsonTVName() {
        return this.jsonTVName;
    }

    public String getJsonYearName() {
        return this.jsonYearName;
    }

    public String getJsonYearNameId() {
        return this.jsonYearNameId;
    }

    public String getRuleVideoActor() {
        return this.ruleVideoActor;
    }

    public String getRuleVideoCover() {
        return this.ruleVideoCover;
    }

    public String getRuleVideoLink() {
        return this.ruleVideoLink;
    }

    public String getRuleVideoList() {
        return this.ruleVideoList;
    }

    public String getRuleVideoNumber() {
        return this.ruleVideoNumber;
    }

    public String getRuleVideoTitle() {
        return this.ruleVideoTitle;
    }

    public int getSerialNumber() {
        return this.serialNumber;
    }

    public int getVersion() {
        return this.version;
    }

    public String getVideoCoverPrefix() {
        return this.videoCoverPrefix;
    }

    public String getVideoLinkPrefix() {
        return this.videoLinkPrefix;
    }

    public String getWebAnimUrlCommon() {
        return this.webAnimUrlCommon;
    }

    public String getWebAnimUrlP1() {
        return this.webAnimUrlP1;
    }

    public String getWebAnimUrlSpecial() {
        return this.webAnimUrlSpecial;
    }

    public String getWebArtUrlCommon() {
        return this.webArtUrlCommon;
    }

    public String getWebArtUrlP1() {
        return this.webArtUrlP1;
    }

    public String getWebArtUrlSpecial() {
        return this.webArtUrlSpecial;
    }

    public String getWebMovieUrlCommon() {
        return this.webMovieUrlCommon;
    }

    public String getWebMovieUrlP1() {
        return this.webMovieUrlP1;
    }

    public String getWebMovieUrlSpecial() {
        return this.webMovieUrlSpecial;
    }

    public String getWebNewestUrlCommon() {
        return this.webNewestUrlCommon;
    }

    public String getWebNewestUrlP1() {
        return this.webNewestUrlP1;
    }

    public String getWebSourceBaseUrl() {
        return this.webSourceBaseUrl;
    }

    public String getWebSourceSiteName() {
        return this.webSourceSiteName;
    }

    public String getWebTVUrlCommon() {
        return this.webTVUrlCommon;
    }

    public String getWebTVUrlP1() {
        return this.webTVUrlP1;
    }

    public String getWebTVUrlSpecial() {
        return this.webTVUrlSpecial;
    }

    public boolean isCustom() {
        return this.isCustom;
    }

    public boolean isSilentWeb() {
        return this.silentWeb;
    }

    public boolean isUseWebViewReq() {
        return this.useWebViewReq;
    }

    public void setCustom(boolean z) {
        this.isCustom = z;
    }

    public void setHttpUserAgent(String str) {
        this.httpUserAgent = str;
    }

    public void setImgReferer(String str) {
        this.imgReferer = str;
    }

    public void setJsonAnimId(String str) {
        this.jsonAnimId = str;
    }

    public void setJsonAnimName(String str) {
        this.jsonAnimName = str;
    }

    public void setJsonAreaName(String str) {
        this.jsonAreaName = str;
    }

    public void setJsonAreaNameId(String str) {
        this.jsonAreaNameId = str;
    }

    public void setJsonArtId(String str) {
        this.jsonArtId = str;
    }

    public void setJsonArtName(String str) {
        this.jsonArtName = str;
    }

    public void setJsonMovieId(String str) {
        this.jsonMovieId = str;
    }

    public void setJsonMovieName(String str) {
        this.jsonMovieName = str;
    }

    public void setJsonNewestId1(String str) {
        this.jsonNewestId1 = str;
    }

    public void setJsonNewestId2(String str) {
        this.jsonNewestId2 = str;
    }

    public void setJsonNewestName(String str) {
        this.jsonNewestName = str;
    }

    public void setJsonNewestType(String str) {
        this.jsonNewestType = str;
    }

    public void setJsonTVId(String str) {
        this.jsonTVId = str;
    }

    public void setJsonTVName(String str) {
        this.jsonTVName = str;
    }

    public void setJsonYearName(String str) {
        this.jsonYearName = str;
    }

    public void setJsonYearNameId(String str) {
        this.jsonYearNameId = str;
    }

    public void setRuleVideoActor(String str) {
        this.ruleVideoActor = str;
    }

    public void setRuleVideoCover(String str) {
        this.ruleVideoCover = str;
    }

    public void setRuleVideoLink(String str) {
        this.ruleVideoLink = str;
    }

    public void setRuleVideoList(String str) {
        this.ruleVideoList = str;
    }

    public void setRuleVideoNumber(String str) {
        this.ruleVideoNumber = str;
    }

    public void setRuleVideoTitle(String str) {
        this.ruleVideoTitle = str;
    }

    public void setSerialNumber(int i) {
        this.serialNumber = i;
    }

    public void setSilentWeb(boolean z) {
        this.silentWeb = z;
    }

    public void setUseWebViewReq(boolean z) {
        this.useWebViewReq = z;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public void setVideoCoverPrefix(String str) {
        this.videoCoverPrefix = str;
    }

    public void setVideoLinkPrefix(String str) {
        this.videoLinkPrefix = str;
    }

    public void setWebAnimUrlCommon(String str) {
        this.webAnimUrlCommon = str;
    }

    public void setWebAnimUrlP1(String str) {
        this.webAnimUrlP1 = str;
    }

    public void setWebAnimUrlSpecial(String str) {
        this.webAnimUrlSpecial = str;
    }

    public void setWebArtUrlCommon(String str) {
        this.webArtUrlCommon = str;
    }

    public void setWebArtUrlP1(String str) {
        this.webArtUrlP1 = str;
    }

    public void setWebArtUrlSpecial(String str) {
        this.webArtUrlSpecial = str;
    }

    public void setWebMovieUrlCommon(String str) {
        this.webMovieUrlCommon = str;
    }

    public void setWebMovieUrlP1(String str) {
        this.webMovieUrlP1 = str;
    }

    public void setWebMovieUrlSpecial(String str) {
        this.webMovieUrlSpecial = str;
    }

    public void setWebNewestUrlCommon(String str) {
        this.webNewestUrlCommon = str;
    }

    public void setWebNewestUrlP1(String str) {
        this.webNewestUrlP1 = str;
    }

    public void setWebSourceBaseUrl(String str) {
        this.webSourceBaseUrl = str;
    }

    public void setWebSourceSiteName(String str) {
        this.webSourceSiteName = str;
    }

    public void setWebTVUrlCommon(String str) {
        this.webTVUrlCommon = str;
    }

    public void setWebTVUrlP1(String str) {
        this.webTVUrlP1 = str;
    }

    public void setWebTVUrlSpecial(String str) {
        this.webTVUrlSpecial = str;
    }
}

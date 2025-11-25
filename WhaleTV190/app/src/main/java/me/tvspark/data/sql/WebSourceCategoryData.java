package me.tvspark.data.sql;

import java.io.Serializable;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class WebSourceCategoryData extends LitePalSupport implements Serializable, Cloneable {
    private String httpUserAgent;
    private int serialNumber;
    private int version;
    private String webSourceBaseUrl = "";
    private String webSourceSiteName = "";
    private String imgReferer = "none";
    private String webMovieUrlSpecial = "";
    private String webMovieUrlP1 = "";
    private String webMovieUrlCommon = "";
    private String webTVUrlSpecial = "";
    private String webTVUrlP1 = "";
    private String webTVUrlCommon = "";
    private String webAnimUrlSpecial = "";
    private String webAnimUrlP1 = "";
    private String webAnimUrlCommon = "";
    private String webArtUrlSpecial = "";
    private String webArtUrlP1 = "";
    private String webArtUrlCommon = "";
    private String jsonAreaName = "[]";
    private String jsonAreaNameId = "[]";
    private String jsonYearNameId = "[]";
    private String jsonMovieName = "[]";
    private String jsonMovieId = "[]";
    private String jsonTVName = "[]";
    private String jsonTVId = "[]";
    private String jsonAnimName = "[]";
    private String jsonAnimId = "[]";
    private String jsonArtName = "[]";
    private String jsonArtId = "[]";
    private String ruleVideoList = "";
    private String ruleVideoLink = "";
    private String videoLinkPrefix = "";
    private String ruleVideoTitle = "";
    private String ruleVideoNumber = "";
    private String ruleVideoCover = "";
    private String videoCoverPrefix = "";
    private String ruleVideoActor = "";
    private String jsonNewestName = "[]";
    private String webNewestUrlP1 = "";
    private String webNewestUrlCommon = "";
    private String jsonNewestId1 = "[]";
    private String jsonNewestId2 = "[]";
    private String jsonNewestType = "[]";

    public String getImgReferer() {
        return this.imgReferer;
    }

    public void setImgReferer(String str) {
        this.imgReferer = str;
    }

    public String getJsonAreaName() {
        return this.jsonAreaName;
    }

    public void setJsonAreaName(String str) {
        this.jsonAreaName = str;
    }

    public String getJsonNewestName() {
        return this.jsonNewestName;
    }

    public void setJsonNewestName(String str) {
        this.jsonNewestName = str;
    }

    public String getWebNewestUrlP1() {
        return this.webNewestUrlP1;
    }

    public void setWebNewestUrlP1(String str) {
        this.webNewestUrlP1 = str;
    }

    public String getWebNewestUrlCommon() {
        return this.webNewestUrlCommon;
    }

    public void setWebNewestUrlCommon(String str) {
        this.webNewestUrlCommon = str;
    }

    public String getJsonNewestId1() {
        return this.jsonNewestId1;
    }

    public void setJsonNewestId1(String str) {
        this.jsonNewestId1 = str;
    }

    public String getJsonNewestId2() {
        return this.jsonNewestId2;
    }

    public void setJsonNewestId2(String str) {
        this.jsonNewestId2 = str;
    }

    public String getJsonNewestType() {
        return this.jsonNewestType;
    }

    public void setJsonNewestType(String str) {
        this.jsonNewestType = str;
    }

    public int getVersion() {
        return this.version;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public String getWebMovieUrlSpecial() {
        return this.webMovieUrlSpecial;
    }

    public void setWebMovieUrlSpecial(String str) {
        this.webMovieUrlSpecial = str;
    }

    public String getWebMovieUrlP1() {
        return this.webMovieUrlP1;
    }

    public void setWebMovieUrlP1(String str) {
        this.webMovieUrlP1 = str;
    }

    public String getWebMovieUrlCommon() {
        return this.webMovieUrlCommon;
    }

    public void setWebMovieUrlCommon(String str) {
        this.webMovieUrlCommon = str;
    }

    public String getWebTVUrlP1() {
        return this.webTVUrlP1;
    }

    public void setWebTVUrlP1(String str) {
        this.webTVUrlP1 = str;
    }

    public String getWebTVUrlCommon() {
        return this.webTVUrlCommon;
    }

    public void setWebTVUrlCommon(String str) {
        this.webTVUrlCommon = str;
    }

    public String getWebTVUrlSpecial() {
        return this.webTVUrlSpecial;
    }

    public void setWebTVUrlSpecial(String str) {
        this.webTVUrlSpecial = str;
    }

    public String getWebAnimUrlSpecial() {
        return this.webAnimUrlSpecial;
    }

    public void setWebAnimUrlSpecial(String str) {
        this.webAnimUrlSpecial = str;
    }

    public String getWebArtUrlSpecial() {
        return this.webArtUrlSpecial;
    }

    public void setWebArtUrlSpecial(String str) {
        this.webArtUrlSpecial = str;
    }

    public String getWebAnimUrlP1() {
        return this.webAnimUrlP1;
    }

    public void setWebAnimUrlP1(String str) {
        this.webAnimUrlP1 = str;
    }

    public String getWebAnimUrlCommon() {
        return this.webAnimUrlCommon;
    }

    public void setWebAnimUrlCommon(String str) {
        this.webAnimUrlCommon = str;
    }

    public String getWebArtUrlP1() {
        return this.webArtUrlP1;
    }

    public void setWebArtUrlP1(String str) {
        this.webArtUrlP1 = str;
    }

    public String getWebArtUrlCommon() {
        return this.webArtUrlCommon;
    }

    public void setWebArtUrlCommon(String str) {
        this.webArtUrlCommon = str;
    }

    public String getJsonAreaNameId() {
        return this.jsonAreaNameId;
    }

    public void setJsonAreaNameId(String str) {
        this.jsonAreaNameId = str;
    }

    public String getJsonYearNameId() {
        return this.jsonYearNameId;
    }

    public void setJsonYearNameId(String str) {
        this.jsonYearNameId = str;
    }

    public String getJsonMovieName() {
        return this.jsonMovieName;
    }

    public void setJsonMovieName(String str) {
        this.jsonMovieName = str;
    }

    public String getJsonMovieId() {
        return this.jsonMovieId;
    }

    public void setJsonMovieId(String str) {
        this.jsonMovieId = str;
    }

    public String getJsonTVName() {
        return this.jsonTVName;
    }

    public void setJsonTVName(String str) {
        this.jsonTVName = str;
    }

    public String getJsonTVId() {
        return this.jsonTVId;
    }

    public void setJsonTVId(String str) {
        this.jsonTVId = str;
    }

    public String getJsonAnimName() {
        return this.jsonAnimName;
    }

    public void setJsonAnimName(String str) {
        this.jsonAnimName = str;
    }

    public String getJsonAnimId() {
        return this.jsonAnimId;
    }

    public void setJsonAnimId(String str) {
        this.jsonAnimId = str;
    }

    public String getJsonArtName() {
        return this.jsonArtName;
    }

    public void setJsonArtName(String str) {
        this.jsonArtName = str;
    }

    public String getJsonArtId() {
        return this.jsonArtId;
    }

    public void setJsonArtId(String str) {
        this.jsonArtId = str;
    }

    public String getRuleVideoList() {
        return this.ruleVideoList;
    }

    public void setRuleVideoList(String str) {
        this.ruleVideoList = str;
    }

    public String getRuleVideoLink() {
        return this.ruleVideoLink;
    }

    public void setRuleVideoLink(String str) {
        this.ruleVideoLink = str;
    }

    public String getVideoLinkPrefix() {
        return this.videoLinkPrefix;
    }

    public void setVideoLinkPrefix(String str) {
        this.videoLinkPrefix = str;
    }

    public String getRuleVideoTitle() {
        return this.ruleVideoTitle;
    }

    public void setRuleVideoTitle(String str) {
        this.ruleVideoTitle = str;
    }

    public String getRuleVideoNumber() {
        return this.ruleVideoNumber;
    }

    public void setRuleVideoNumber(String str) {
        this.ruleVideoNumber = str;
    }

    public String getRuleVideoCover() {
        return this.ruleVideoCover;
    }

    public void setRuleVideoCover(String str) {
        this.ruleVideoCover = str;
    }

    public String getVideoCoverPrefix() {
        return this.videoCoverPrefix;
    }

    public void setVideoCoverPrefix(String str) {
        this.videoCoverPrefix = str;
    }

    public String getRuleVideoActor() {
        return this.ruleVideoActor;
    }

    public void setRuleVideoActor(String str) {
        this.ruleVideoActor = str;
    }

    public int getSerialNumber() {
        return this.serialNumber;
    }

    public void setSerialNumber(int i) {
        this.serialNumber = i;
    }

    public String getWebSourceBaseUrl() {
        return this.webSourceBaseUrl;
    }

    public void setWebSourceBaseUrl(String str) {
        this.webSourceBaseUrl = str;
    }

    public String getWebSourceSiteName() {
        return this.webSourceSiteName;
    }

    public void setWebSourceSiteName(String str) {
        this.webSourceSiteName = str;
    }

    public String getHttpUserAgent() {
        return this.httpUserAgent;
    }

    public void setHttpUserAgent(String str) {
        this.httpUserAgent = str;
    }
}

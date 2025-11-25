package com.example.whale.data.sql;

//import com.efs.sdk.base.Constants;

import org.litepal.crud.LitePalSupport;

import java.io.Serializable;

public class WebSourceIndexData extends LitePalSupport implements Serializable, Cloneable {
    public int appVer;
    public String httpUserAgent = "";
    public String imgReferer = "none";
    public int index1VideoTypeId;
    public int index2VideoTypeId;
    public int index3VideoTypeId;
    public int index4VideoTypeId;
    public String indexBannerCoverPrefix = "";
    public String indexBannerLinkPrefix = "";
    public String indexOtherCoverPrefix = "";
    public String indexOtherLinkPrefix = "";
    public boolean isCustom;
    public String ruleIndex1List = "";
    public String ruleIndex2List = "";
    public String ruleIndex3List = "";
    public String ruleIndex4List = "";
    public String ruleIndexBannerActor = "";
    public String ruleIndexBannerCover = "";
    public String ruleIndexBannerLink = "";
    public String ruleIndexBannerList = "";
    public String ruleIndexBannerNumber = "";
    public String ruleIndexBannerTitle = "";
    public String ruleIndexOtherActor = "";
    public String ruleIndexOtherCover = "";
    public String ruleIndexOtherLink = "";
    public String ruleIndexOtherNumber = "";
    public String ruleIndexOtherTitle = "";
    public String ruleSearchActor = "";
    public String ruleSearchCover = "";
    public String ruleSearchLink = "";
    public String ruleSearchList = "";
    public String ruleSearchNumber = "";
    public String ruleSearchTitle = "";
    public String searchCoverPrefix = "";
    public String searchLinkPrefix = "";
    public String searchPostData = "";
    public boolean searchUseWebView;
    public int serialNumber;
    public boolean silentWeb;
    public boolean useWebViewReq;
    public int version;
    public String webIndexUrl = "";
    public String webSearchUrl = "";
    public String webSourceBaseUrl = "";
    public String webSourceSiteName = "";

    @Override // java.lang.Object
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public int getAppVer() {
        return this.appVer;
    }

    public String getHttpUserAgent() {
        return this.httpUserAgent;
    }

    public String getImgReferer() {
        return this.imgReferer;
    }

    public int getIndex1VideoTypeId() {
        return this.index1VideoTypeId;
    }

    public int getIndex2VideoTypeId() {
        return this.index2VideoTypeId;
    }

    public int getIndex3VideoTypeId() {
        return this.index3VideoTypeId;
    }

    public int getIndex4VideoTypeId() {
        return this.index4VideoTypeId;
    }

    public String getIndexBannerCoverPrefix() {
        return this.indexBannerCoverPrefix;
    }

    public String getIndexBannerLinkPrefix() {
        return this.indexBannerLinkPrefix;
    }

    public String getIndexOtherCoverPrefix() {
        return this.indexOtherCoverPrefix;
    }

    public String getIndexOtherLinkPrefix() {
        return this.indexOtherLinkPrefix;
    }

    public String getRuleIndex1List() {
        return this.ruleIndex1List;
    }

    public String getRuleIndex2List() {
        return this.ruleIndex2List;
    }

    public String getRuleIndex3List() {
        return this.ruleIndex3List;
    }

    public String getRuleIndex4List() {
        return this.ruleIndex4List;
    }

    public String getRuleIndexBannerActor() {
        return this.ruleIndexBannerActor;
    }

    public String getRuleIndexBannerCover() {
        return this.ruleIndexBannerCover;
    }

    public String getRuleIndexBannerLink() {
        return this.ruleIndexBannerLink;
    }

    public String getRuleIndexBannerList() {
        return this.ruleIndexBannerList;
    }

    public String getRuleIndexBannerNumber() {
        return this.ruleIndexBannerNumber;
    }

    public String getRuleIndexBannerTitle() {
        return this.ruleIndexBannerTitle;
    }

    public String getRuleIndexOtherActor() {
        return this.ruleIndexOtherActor;
    }

    public String getRuleIndexOtherCover() {
        return this.ruleIndexOtherCover;
    }

    public String getRuleIndexOtherLink() {
        return this.ruleIndexOtherLink;
    }

    public String getRuleIndexOtherNumber() {
        return this.ruleIndexOtherNumber;
    }

    public String getRuleIndexOtherTitle() {
        return this.ruleIndexOtherTitle;
    }

    public String getRuleSearchActor() {
        return this.ruleSearchActor;
    }

    public String getRuleSearchCover() {
        return this.ruleSearchCover;
    }

    public String getRuleSearchLink() {
        return this.ruleSearchLink;
    }

    public String getRuleSearchList() {
        return this.ruleSearchList;
    }

    public String getRuleSearchNumber() {
        return this.ruleSearchNumber;
    }

    public String getRuleSearchTitle() {
        return this.ruleSearchTitle;
    }

    public String getSearchCoverPrefix() {
        return this.searchCoverPrefix;
    }

    public String getSearchLinkPrefix() {
        return this.searchLinkPrefix;
    }

    public String getSearchPostData() {
        return this.searchPostData;
    }

    public int getSerialNumber() {
        return this.serialNumber;
    }

    public int getVersion() {
        return this.version;
    }

    public String getWebIndexUrl() {
        return this.webIndexUrl;
    }

    public String getWebSearchUrl() {
        return this.webSearchUrl;
    }

    public String getWebSourceBaseUrl() {
        return this.webSourceBaseUrl;
    }

    public String getWebSourceSiteName() {
        return this.webSourceSiteName;
    }

    public boolean isCustom() {
        return this.isCustom;
    }

    public boolean isSearchUseWebView() {
        return this.searchUseWebView;
    }

    public boolean isSilentWeb() {
        return this.silentWeb;
    }

    public boolean isUseWebViewReq() {
        return this.useWebViewReq;
    }

    public void setAppVer(int i) {
        this.appVer = i;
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

    public void setIndex1VideoTypeId(int i) {
        this.index1VideoTypeId = i;
    }

    public void setIndex2VideoTypeId(int i) {
        this.index2VideoTypeId = i;
    }

    public void setIndex3VideoTypeId(int i) {
        this.index3VideoTypeId = i;
    }

    public void setIndex4VideoTypeId(int i) {
        this.index4VideoTypeId = i;
    }

    public void setIndexBannerCoverPrefix(String str) {
        this.indexBannerCoverPrefix = str;
    }

    public void setIndexBannerLinkPrefix(String str) {
        this.indexBannerLinkPrefix = str;
    }

    public void setIndexOtherCoverPrefix(String str) {
        this.indexOtherCoverPrefix = str;
    }

    public void setIndexOtherLinkPrefix(String str) {
        this.indexOtherLinkPrefix = str;
    }

    public void setRuleIndex1List(String str) {
        this.ruleIndex1List = str;
    }

    public void setRuleIndex2List(String str) {
        this.ruleIndex2List = str;
    }

    public void setRuleIndex3List(String str) {
        this.ruleIndex3List = str;
    }

    public void setRuleIndex4List(String str) {
        this.ruleIndex4List = str;
    }

    public void setRuleIndexBannerActor(String str) {
        this.ruleIndexBannerActor = str;
    }

    public void setRuleIndexBannerCover(String str) {
        this.ruleIndexBannerCover = str;
    }

    public void setRuleIndexBannerLink(String str) {
        this.ruleIndexBannerLink = str;
    }

    public void setRuleIndexBannerList(String str) {
        this.ruleIndexBannerList = str;
    }

    public void setRuleIndexBannerNumber(String str) {
        this.ruleIndexBannerNumber = str;
    }

    public void setRuleIndexBannerTitle(String str) {
        this.ruleIndexBannerTitle = str;
    }

    public void setRuleIndexOtherActor(String str) {
        this.ruleIndexOtherActor = str;
    }

    public void setRuleIndexOtherCover(String str) {
        this.ruleIndexOtherCover = str;
    }

    public void setRuleIndexOtherLink(String str) {
        this.ruleIndexOtherLink = str;
    }

    public void setRuleIndexOtherNumber(String str) {
        this.ruleIndexOtherNumber = str;
    }

    public void setRuleIndexOtherTitle(String str) {
        this.ruleIndexOtherTitle = str;
    }

    public void setRuleSearchActor(String str) {
        this.ruleSearchActor = str;
    }

    public void setRuleSearchCover(String str) {
        this.ruleSearchCover = str;
    }

    public void setRuleSearchLink(String str) {
        this.ruleSearchLink = str;
    }

    public void setRuleSearchList(String str) {
        this.ruleSearchList = str;
    }

    public void setRuleSearchNumber(String str) {
        this.ruleSearchNumber = str;
    }

    public void setRuleSearchTitle(String str) {
        this.ruleSearchTitle = str;
    }

    public void setSearchCoverPrefix(String str) {
        this.searchCoverPrefix = str;
    }

    public void setSearchLinkPrefix(String str) {
        this.searchLinkPrefix = str;
    }

    public void setSearchPostData(String str) {
        this.searchPostData = str;
    }

    public void setSearchUseWebView(boolean z) {
        this.searchUseWebView = z;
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

    public void setWebIndexUrl(String str) {
        this.webIndexUrl = str;
    }

    public void setWebSearchUrl(String str) {
        this.webSearchUrl = str;
    }

    public void setWebSourceBaseUrl(String str) {
        this.webSourceBaseUrl = str;
    }

    public void setWebSourceSiteName(String str) {
        this.webSourceSiteName = str;
    }
}

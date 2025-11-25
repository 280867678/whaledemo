package me.tvspark.data.sql;

import java.io.Serializable;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class WebSourceIndexData extends LitePalSupport implements Serializable, Cloneable {
    private int index1VideoTypeId;
    private int index2VideoTypeId;
    private int index3VideoTypeId;
    private int index4VideoTypeId;
    private int indexBannerVideoTypeId;
    private int serialNumber;
    private int version;
    private String webSourceBaseUrl = "";
    private String webSourceSiteName = "";
    private String httpUserAgent = "";
    private String webIndexUrl = "";
    private String imgReferer = "none";
    private String ruleIndexBannerList = "";
    private String ruleIndexBannerLink = "";
    private String indexBannerLinkPrefix = "";
    private String ruleIndexBannerTitle = "";
    private String ruleIndexBannerNumber = "";
    private String ruleIndexBannerCover = "";
    private String indexBannerCoverPrefix = "";
    private String ruleIndexBannerActor = "";
    private String ruleIndex1List = "";
    private String ruleIndex2List = "";
    private String ruleIndex3List = "";
    private String ruleIndex4List = "";
    private String ruleIndexOtherLink = "";
    private String indexOtherLinkPrefix = "";
    private String ruleIndexOtherTitle = "";
    private String ruleIndexOtherNumber = "";
    private String ruleIndexOtherType = "";
    private String ruleIndexOtherCover = "";
    private String indexOtherCoverPrefix = "";
    private String ruleIndexOtherActor = "";
    private String webSearchUrl = "";
    private String ruleSearchList = "";
    private String ruleSearchLink = "";
    private String searchLinkPrefix = "";
    private String ruleSearchTitle = "";
    private String ruleSearchNumber = "";
    private String ruleSearchCover = "";
    private String searchCoverPrefix = "";
    private String ruleSearchActor = "";
    private boolean XMLHttpRequestSearch = false;

    public String getImgReferer() {
        return this.imgReferer;
    }

    public void setImgReferer(String str) {
        this.imgReferer = str;
    }

    public boolean isXMLHttpRequestSearch() {
        return this.XMLHttpRequestSearch;
    }

    public void setXMLHttpRequestSearch(boolean z) {
        this.XMLHttpRequestSearch = z;
    }

    public String getRuleSearchList() {
        return this.ruleSearchList;
    }

    public void setRuleSearchList(String str) {
        this.ruleSearchList = str;
    }

    public String getRuleSearchLink() {
        return this.ruleSearchLink;
    }

    public void setRuleSearchLink(String str) {
        this.ruleSearchLink = str;
    }

    public String getSearchLinkPrefix() {
        return this.searchLinkPrefix;
    }

    public void setSearchLinkPrefix(String str) {
        this.searchLinkPrefix = str;
    }

    public String getRuleSearchTitle() {
        return this.ruleSearchTitle;
    }

    public void setRuleSearchTitle(String str) {
        this.ruleSearchTitle = str;
    }

    public String getRuleSearchNumber() {
        return this.ruleSearchNumber;
    }

    public void setRuleSearchNumber(String str) {
        this.ruleSearchNumber = str;
    }

    public String getRuleSearchCover() {
        return this.ruleSearchCover;
    }

    public void setRuleSearchCover(String str) {
        this.ruleSearchCover = str;
    }

    public String getSearchCoverPrefix() {
        return this.searchCoverPrefix;
    }

    public void setSearchCoverPrefix(String str) {
        this.searchCoverPrefix = str;
    }

    public String getRuleSearchActor() {
        return this.ruleSearchActor;
    }

    public void setRuleSearchActor(String str) {
        this.ruleSearchActor = str;
    }

    public String getWebSearchUrl() {
        return this.webSearchUrl;
    }

    public void setWebSearchUrl(String str) {
        this.webSearchUrl = str;
    }

    public int getVersion() {
        return this.version;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public int getSerialNumber() {
        return this.serialNumber;
    }

    public void setSerialNumber(int i) {
        this.serialNumber = i;
    }

    public String getIndexBannerLinkPrefix() {
        return this.indexBannerLinkPrefix;
    }

    public void setIndexBannerLinkPrefix(String str) {
        this.indexBannerLinkPrefix = str;
    }

    public String getIndexBannerCoverPrefix() {
        return this.indexBannerCoverPrefix;
    }

    public void setIndexBannerCoverPrefix(String str) {
        this.indexBannerCoverPrefix = str;
    }

    public String getIndexOtherLinkPrefix() {
        return this.indexOtherLinkPrefix;
    }

    public void setIndexOtherLinkPrefix(String str) {
        this.indexOtherLinkPrefix = str;
    }

    public String getIndexOtherCoverPrefix() {
        return this.indexOtherCoverPrefix;
    }

    public void setIndexOtherCoverPrefix(String str) {
        this.indexOtherCoverPrefix = str;
    }

    public String getRuleIndexBannerList() {
        return this.ruleIndexBannerList;
    }

    public void setRuleIndexBannerList(String str) {
        this.ruleIndexBannerList = str;
    }

    public String getRuleIndexBannerLink() {
        return this.ruleIndexBannerLink;
    }

    public void setRuleIndexBannerLink(String str) {
        this.ruleIndexBannerLink = str;
    }

    public String getRuleIndexBannerTitle() {
        return this.ruleIndexBannerTitle;
    }

    public void setRuleIndexBannerTitle(String str) {
        this.ruleIndexBannerTitle = str;
    }

    public String getRuleIndexBannerNumber() {
        return this.ruleIndexBannerNumber;
    }

    public void setRuleIndexBannerNumber(String str) {
        this.ruleIndexBannerNumber = str;
    }

    public String getRuleIndexBannerCover() {
        return this.ruleIndexBannerCover;
    }

    public void setRuleIndexBannerCover(String str) {
        this.ruleIndexBannerCover = str;
    }

    public String getRuleIndexBannerActor() {
        return this.ruleIndexBannerActor;
    }

    public void setRuleIndexBannerActor(String str) {
        this.ruleIndexBannerActor = str;
    }

    public String getRuleIndex1List() {
        return this.ruleIndex1List;
    }

    public void setRuleIndex1List(String str) {
        this.ruleIndex1List = str;
    }

    public String getRuleIndex2List() {
        return this.ruleIndex2List;
    }

    public void setRuleIndex2List(String str) {
        this.ruleIndex2List = str;
    }

    public String getRuleIndex3List() {
        return this.ruleIndex3List;
    }

    public void setRuleIndex3List(String str) {
        this.ruleIndex3List = str;
    }

    public String getRuleIndex4List() {
        return this.ruleIndex4List;
    }

    public void setRuleIndex4List(String str) {
        this.ruleIndex4List = str;
    }

    public String getRuleIndexOtherLink() {
        return this.ruleIndexOtherLink;
    }

    public void setRuleIndexOtherLink(String str) {
        this.ruleIndexOtherLink = str;
    }

    public String getRuleIndexOtherTitle() {
        return this.ruleIndexOtherTitle;
    }

    public void setRuleIndexOtherTitle(String str) {
        this.ruleIndexOtherTitle = str;
    }

    public String getRuleIndexOtherNumber() {
        return this.ruleIndexOtherNumber;
    }

    public void setRuleIndexOtherNumber(String str) {
        this.ruleIndexOtherNumber = str;
    }

    public int getIndexBannerVideoTypeId() {
        return this.indexBannerVideoTypeId;
    }

    public void setIndexBannerVideoTypeId(int i) {
        this.indexBannerVideoTypeId = i;
    }

    public int getIndex1VideoTypeId() {
        return this.index1VideoTypeId;
    }

    public void setIndex1VideoTypeId(int i) {
        this.index1VideoTypeId = i;
    }

    public int getIndex2VideoTypeId() {
        return this.index2VideoTypeId;
    }

    public void setIndex2VideoTypeId(int i) {
        this.index2VideoTypeId = i;
    }

    public int getIndex3VideoTypeId() {
        return this.index3VideoTypeId;
    }

    public void setIndex3VideoTypeId(int i) {
        this.index3VideoTypeId = i;
    }

    public int getIndex4VideoTypeId() {
        return this.index4VideoTypeId;
    }

    public void setIndex4VideoTypeId(int i) {
        this.index4VideoTypeId = i;
    }

    public String getRuleIndexOtherCover() {
        return this.ruleIndexOtherCover;
    }

    public void setRuleIndexOtherCover(String str) {
        this.ruleIndexOtherCover = str;
    }

    public String getRuleIndexOtherType() {
        return this.ruleIndexOtherType;
    }

    public void setRuleIndexOtherType(String str) {
        this.ruleIndexOtherType = str;
    }

    public String getRuleIndexOtherActor() {
        return this.ruleIndexOtherActor;
    }

    public void setRuleIndexOtherActor(String str) {
        this.ruleIndexOtherActor = str;
    }

    public String getWebIndexUrl() {
        return this.webIndexUrl;
    }

    public void setWebIndexUrl(String str) {
        this.webIndexUrl = str;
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

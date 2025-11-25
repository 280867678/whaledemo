package com.example.whale.data.sql;

//import com.efs.sdk.base.Constants;

import org.litepal.crud.LitePalSupport;

import java.io.Serializable;

public class WebSourceDownloadData extends LitePalSupport implements Serializable, Cloneable {
    public String charset = "";
    public String httpUserAgent = "";
    public String imgReferer = "none";
    public String indexCoverPrefix = "";
    public String indexLinkPrefix = "";
    public String jsonCopyUrl = "[]";
    public String jsonJumpUrl = "[]";
    public String ruleCover = "";
    public String ruleDesc = "";
    public String ruleDetailHtml = "";
    public String ruleDetailTitle = "";
    public String ruleLink = "";
    public String ruleList = "";
    public String ruleScore = "";
    public String ruleTag = "";
    public String ruleTitle = "";
    public String searchPostFix = "";
    public int serialNumber;
    public int skipCountIndex;
    public int skipCountSearch;
    public int version;
    public String webIndexListUrl = "";
    public String webIndexListUrlP1 = "";
    public String webSearchListUrl = "";
    public String webSearchListUrlP1 = "";
    public String webSourceBaseUrl = "";
    public String webSourceSiteName = "";

    @Override // java.lang.Object
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public String getCharset() {
        return this.charset;
    }

    public String getHttpUserAgent() {
        return this.httpUserAgent;
    }

    public String getImgReferer() {
        return this.imgReferer;
    }

    public String getIndexCoverPrefix() {
        return this.indexCoverPrefix;
    }

    public String getIndexLinkPrefix() {
        return this.indexLinkPrefix;
    }

    public String getJsonCopyUrl() {
        return this.jsonCopyUrl;
    }

    public String getJsonJumpUrl() {
        return this.jsonJumpUrl;
    }

    public String getRuleCover() {
        return this.ruleCover;
    }

    public String getRuleDesc() {
        return this.ruleDesc;
    }

    public String getRuleDetailHtml() {
        return this.ruleDetailHtml;
    }

    public String getRuleDetailTitle() {
        return this.ruleDetailTitle;
    }

    public String getRuleLink() {
        return this.ruleLink;
    }

    public String getRuleList() {
        return this.ruleList;
    }

    public String getRuleScore() {
        return this.ruleScore;
    }

    public String getRuleTag() {
        return this.ruleTag;
    }

    public String getRuleTitle() {
        return this.ruleTitle;
    }

    public String getSearchPostFix() {
        return this.searchPostFix;
    }

    public int getSerialNumber() {
        return this.serialNumber;
    }

    public int getSkipCountIndex() {
        return this.skipCountIndex;
    }

    public int getSkipCountSearch() {
        return this.skipCountSearch;
    }

    public int getVersion() {
        return this.version;
    }

    public String getWebIndexListUrl() {
        return this.webIndexListUrl;
    }

    public String getWebIndexListUrlP1() {
        return this.webIndexListUrlP1;
    }

    public String getWebSearchListUrl() {
        return this.webSearchListUrl;
    }

    public String getWebSearchListUrlP1() {
        return this.webSearchListUrlP1;
    }

    public String getWebSourceBaseUrl() {
        return this.webSourceBaseUrl;
    }

    public String getWebSourceSiteName() {
        return this.webSourceSiteName;
    }

    public void setCharset(String str) {
        this.charset = str;
    }

    public void setHttpUserAgent(String str) {
        this.httpUserAgent = str;
    }

    public void setImgReferer(String str) {
        this.imgReferer = str;
    }

    public void setIndexCoverPrefix(String str) {
        this.indexCoverPrefix = str;
    }

    public void setIndexLinkPrefix(String str) {
        this.indexLinkPrefix = str;
    }

    public void setJsonCopyUrl(String str) {
        this.jsonCopyUrl = str;
    }

    public void setJsonJumpUrl(String str) {
        this.jsonJumpUrl = str;
    }

    public void setRuleCover(String str) {
        this.ruleCover = str;
    }

    public void setRuleDesc(String str) {
        this.ruleDesc = str;
    }

    public void setRuleDetailHtml(String str) {
        this.ruleDetailHtml = str;
    }

    public void setRuleDetailTitle(String str) {
        this.ruleDetailTitle = str;
    }

    public void setRuleLink(String str) {
        this.ruleLink = str;
    }

    public void setRuleList(String str) {
        this.ruleList = str;
    }

    public void setRuleScore(String str) {
        this.ruleScore = str;
    }

    public void setRuleTag(String str) {
        this.ruleTag = str;
    }

    public void setRuleTitle(String str) {
        this.ruleTitle = str;
    }

    public void setSearchPostFix(String str) {
        this.searchPostFix = str;
    }

    public void setSerialNumber(int i) {
        this.serialNumber = i;
    }

    public void setSkipCountIndex(int i) {
        this.skipCountIndex = i;
    }

    public void setSkipCountSearch(int i) {
        this.skipCountSearch = i;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public void setWebIndexListUrl(String str) {
        this.webIndexListUrl = str;
    }

    public void setWebIndexListUrlP1(String str) {
        this.webIndexListUrlP1 = str;
    }

    public void setWebSearchListUrl(String str) {
        this.webSearchListUrl = str;
    }

    public void setWebSearchListUrlP1(String str) {
        this.webSearchListUrlP1 = str;
    }

    public void setWebSourceBaseUrl(String str) {
        this.webSourceBaseUrl = str;
    }

    public void setWebSourceSiteName(String str) {
        this.webSourceSiteName = str;
    }
}

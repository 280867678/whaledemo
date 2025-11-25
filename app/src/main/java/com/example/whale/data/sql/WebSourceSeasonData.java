package com.example.whale.data.sql;

//import com.efs.sdk.base.Constants;

import org.litepal.crud.LitePalSupport;

import java.io.Serializable;

public class WebSourceSeasonData extends LitePalSupport implements Serializable, Cloneable {
    public boolean episoeListReverse;
    public String httpUserAgent = "";
    public String imgReferer = "none";
    public boolean isCanIframe;
    public boolean isCustom;
    public String ruleChannelList = "";
    public String ruleDownloadLink = "";
    public String ruleDownloadLinkPrefix = "";
    public String ruleDownloadList = "";
    public String ruleDownloadName = "";
    public String ruleEpisodeLink = "";
    public String ruleEpisodeLinkPrefix = "";
    public String ruleEpisodeList = "";
    public String ruleEpisodeName = "";
    public String ruleSeasonCover = "";
    public String ruleSeasonCoverPrefix = "";
    public String ruleSeasonDesc = "";
    public String ruleSeasonInfoList = "";
    public String ruleSeasonTitle = "";
    public int serialNumber;
    public boolean silentWeb;
    public boolean useWebViewReq;
    public int version;
    public String webSourceBaseUrl = "";
    public String webSourceSiteName = "";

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

    public String getRuleChannelList() {
        return this.ruleChannelList;
    }

    public String getRuleDownloadLink() {
        return this.ruleDownloadLink;
    }

    public String getRuleDownloadLinkPrefix() {
        return this.ruleDownloadLinkPrefix;
    }

    public String getRuleDownloadList() {
        return this.ruleDownloadList;
    }

    public String getRuleDownloadName() {
        return this.ruleDownloadName;
    }

    public String getRuleEpisodeLink() {
        return this.ruleEpisodeLink;
    }

    public String getRuleEpisodeLinkPrefix() {
        return this.ruleEpisodeLinkPrefix;
    }

    public String getRuleEpisodeList() {
        return this.ruleEpisodeList;
    }

    public String getRuleEpisodeName() {
        return this.ruleEpisodeName;
    }

    public String getRuleSeasonCover() {
        return this.ruleSeasonCover;
    }

    public String getRuleSeasonCoverPrefix() {
        return this.ruleSeasonCoverPrefix;
    }

    public String getRuleSeasonDesc() {
        return this.ruleSeasonDesc;
    }

    public String getRuleSeasonInfoList() {
        return this.ruleSeasonInfoList;
    }

    public String getRuleSeasonTitle() {
        return this.ruleSeasonTitle;
    }

    public int getSerialNumber() {
        return this.serialNumber;
    }

    public int getVersion() {
        return this.version;
    }

    public String getWebSourceBaseUrl() {
        return this.webSourceBaseUrl;
    }

    public String getWebSourceSiteName() {
        return this.webSourceSiteName;
    }

    public boolean isCanIframe() {
        return this.isCanIframe;
    }

    public boolean isCustom() {
        return this.isCustom;
    }

    public boolean isEpisoeListReverse() {
        return this.episoeListReverse;
    }

    public boolean isSilentWeb() {
        return this.silentWeb;
    }

    public boolean isUseWebViewReq() {
        return this.useWebViewReq;
    }

    public void setCanIframe(boolean z) {
        this.isCanIframe = z;
    }

    public void setCustom(boolean z) {
        this.isCustom = z;
    }

    public void setEpisoeListReverse(boolean z) {
        this.episoeListReverse = z;
    }

    public void setHttpUserAgent(String str) {
        this.httpUserAgent = str;
    }

    public void setImgReferer(String str) {
        this.imgReferer = str;
    }

    public void setRuleChannelList(String str) {
        this.ruleChannelList = str;
    }

    public void setRuleDownloadLink(String str) {
        this.ruleDownloadLink = str;
    }

    public void setRuleDownloadLinkPrefix(String str) {
        this.ruleDownloadLinkPrefix = str;
    }

    public void setRuleDownloadList(String str) {
        this.ruleDownloadList = str;
    }

    public void setRuleDownloadName(String str) {
        this.ruleDownloadName = str;
    }

    public void setRuleEpisodeLink(String str) {
        this.ruleEpisodeLink = str;
    }

    public void setRuleEpisodeLinkPrefix(String str) {
        this.ruleEpisodeLinkPrefix = str;
    }

    public void setRuleEpisodeList(String str) {
        this.ruleEpisodeList = str;
    }

    public void setRuleEpisodeName(String str) {
        this.ruleEpisodeName = str;
    }

    public void setRuleSeasonCover(String str) {
        this.ruleSeasonCover = str;
    }

    public void setRuleSeasonCoverPrefix(String str) {
        this.ruleSeasonCoverPrefix = str;
    }

    public void setRuleSeasonDesc(String str) {
        this.ruleSeasonDesc = str;
    }

    public void setRuleSeasonInfoList(String str) {
        this.ruleSeasonInfoList = str;
    }

    public void setRuleSeasonTitle(String str) {
        this.ruleSeasonTitle = str;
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

    public void setWebSourceBaseUrl(String str) {
        this.webSourceBaseUrl = str;
    }

    public void setWebSourceSiteName(String str) {
        this.webSourceSiteName = str;
    }
}

package me.tvspark.data.sql;

import java.io.Serializable;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class WebSourceSeasonData extends LitePalSupport implements Serializable, Cloneable {
    private boolean episoeListReverse;
    private boolean isCanIframe;
    private int serialNumber;
    private int version;
    private String webSourceBaseUrl = "";
    private String webSourceSiteName = "";
    private String httpUserAgent = "";
    private String imgReferer = "none";
    private String ruleSeasonCover = "";
    private String ruleSeasonCoverPrefix = "";
    private String ruleSeasonTitle = "";
    private String ruleSeasonInfoList = "";
    private String ruleSeasonDesc = "";
    private String ruleChannelList = "";
    private String ruleEpisodeList = "";
    private String ruleEpisodeLink = "";
    private String ruleEpisodeLinkPrefix = "";
    private String ruleEpisodeName = "";
    private String ruleDownloadList = "";
    private String ruleDownloadLink = "";
    private String ruleDownloadLinkPrefix = "";
    private String ruleDownloadName = "";

    public String getImgReferer() {
        return this.imgReferer;
    }

    public void setImgReferer(String str) {
        this.imgReferer = str;
    }

    public boolean isCanIframe() {
        return this.isCanIframe;
    }

    public void setCanIframe(boolean z) {
        this.isCanIframe = z;
    }

    public int getVersion() {
        return this.version;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public boolean isEpisoeListReverse() {
        return this.episoeListReverse;
    }

    public void setEpisoeListReverse(boolean z) {
        this.episoeListReverse = z;
    }

    public String getRuleDownloadList() {
        return this.ruleDownloadList;
    }

    public void setRuleDownloadList(String str) {
        this.ruleDownloadList = str;
    }

    public String getRuleDownloadLink() {
        return this.ruleDownloadLink;
    }

    public void setRuleDownloadLink(String str) {
        this.ruleDownloadLink = str;
    }

    public String getRuleDownloadLinkPrefix() {
        return this.ruleDownloadLinkPrefix;
    }

    public void setRuleDownloadLinkPrefix(String str) {
        this.ruleDownloadLinkPrefix = str;
    }

    public String getRuleDownloadName() {
        return this.ruleDownloadName;
    }

    public void setRuleDownloadName(String str) {
        this.ruleDownloadName = str;
    }

    public String getRuleSeasonCover() {
        return this.ruleSeasonCover;
    }

    public void setRuleSeasonCover(String str) {
        this.ruleSeasonCover = str;
    }

    public String getRuleSeasonCoverPrefix() {
        return this.ruleSeasonCoverPrefix;
    }

    public void setRuleSeasonCoverPrefix(String str) {
        this.ruleSeasonCoverPrefix = str;
    }

    public String getRuleSeasonTitle() {
        return this.ruleSeasonTitle;
    }

    public void setRuleSeasonTitle(String str) {
        this.ruleSeasonTitle = str;
    }

    public String getRuleSeasonInfoList() {
        return this.ruleSeasonInfoList;
    }

    public void setRuleSeasonInfoList(String str) {
        this.ruleSeasonInfoList = str;
    }

    public String getRuleSeasonDesc() {
        return this.ruleSeasonDesc;
    }

    public void setRuleSeasonDesc(String str) {
        this.ruleSeasonDesc = str;
    }

    public String getRuleChannelList() {
        return this.ruleChannelList;
    }

    public void setRuleChannelList(String str) {
        this.ruleChannelList = str;
    }

    public String getRuleEpisodeList() {
        return this.ruleEpisodeList;
    }

    public void setRuleEpisodeList(String str) {
        this.ruleEpisodeList = str;
    }

    public String getRuleEpisodeLink() {
        return this.ruleEpisodeLink;
    }

    public void setRuleEpisodeLink(String str) {
        this.ruleEpisodeLink = str;
    }

    public String getRuleEpisodeLinkPrefix() {
        return this.ruleEpisodeLinkPrefix;
    }

    public void setRuleEpisodeLinkPrefix(String str) {
        this.ruleEpisodeLinkPrefix = str;
    }

    public String getRuleEpisodeName() {
        return this.ruleEpisodeName;
    }

    public void setRuleEpisodeName(String str) {
        this.ruleEpisodeName = str;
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

package me.tvspark.data.sql;

import java.io.Serializable;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class WebSourceDownloadData extends LitePalSupport implements Serializable, Cloneable {
    private int serialNumber;
    private int skipCountIndex;
    private int skipCountSearch;
    private int version;
    private String webSourceBaseUrl = "";
    private String webSourceSiteName = "";
    private String httpUserAgent = "";
    private String imgReferer = "none";
    private String charset = "";
    private String webIndexListUrlP1 = "";
    private String webIndexListUrl = "";
    private String searchPostFix = "";
    private String webSearchListUrlP1 = "";
    private String webSearchListUrl = "";
    private String ruleList = "";
    private String ruleLink = "";
    private String indexLinkPrefix = "";
    private String ruleTitle = "";
    private String ruleScore = "";
    private String ruleCover = "";
    private String indexCoverPrefix = "";
    private String ruleTag = "";
    private String ruleDesc = "";
    private String ruleDetailTitle = "";
    private String ruleDetailHtml = "";
    private String jsonCopyUrl = "[]";
    private String jsonJumpUrl = "[]";

    public String getImgReferer() {
        return this.imgReferer;
    }

    public void setImgReferer(String str) {
        this.imgReferer = str;
    }

    public String getSearchPostFix() {
        return this.searchPostFix;
    }

    public void setSearchPostFix(String str) {
        this.searchPostFix = str;
    }

    public String getCharset() {
        return this.charset;
    }

    public void setCharset(String str) {
        this.charset = str;
    }

    public String getWebIndexListUrlP1() {
        return this.webIndexListUrlP1;
    }

    public void setWebIndexListUrlP1(String str) {
        this.webIndexListUrlP1 = str;
    }

    public String getWebSearchListUrlP1() {
        return this.webSearchListUrlP1;
    }

    public void setWebSearchListUrlP1(String str) {
        this.webSearchListUrlP1 = str;
    }

    public String getJsonCopyUrl() {
        return this.jsonCopyUrl;
    }

    public void setJsonCopyUrl(String str) {
        this.jsonCopyUrl = str;
    }

    public String getJsonJumpUrl() {
        return this.jsonJumpUrl;
    }

    public void setJsonJumpUrl(String str) {
        this.jsonJumpUrl = str;
    }

    public String getRuleDetailTitle() {
        return this.ruleDetailTitle;
    }

    public void setRuleDetailTitle(String str) {
        this.ruleDetailTitle = str;
    }

    public String getRuleDetailHtml() {
        return this.ruleDetailHtml;
    }

    public void setRuleDetailHtml(String str) {
        this.ruleDetailHtml = str;
    }

    public String getRuleList() {
        return this.ruleList;
    }

    public void setRuleList(String str) {
        this.ruleList = str;
    }

    public String getRuleLink() {
        return this.ruleLink;
    }

    public void setRuleLink(String str) {
        this.ruleLink = str;
    }

    public String getIndexLinkPrefix() {
        return this.indexLinkPrefix;
    }

    public void setIndexLinkPrefix(String str) {
        this.indexLinkPrefix = str;
    }

    public String getRuleTitle() {
        return this.ruleTitle;
    }

    public void setRuleTitle(String str) {
        this.ruleTitle = str;
    }

    public String getRuleScore() {
        return this.ruleScore;
    }

    public void setRuleScore(String str) {
        this.ruleScore = str;
    }

    public String getRuleCover() {
        return this.ruleCover;
    }

    public void setRuleCover(String str) {
        this.ruleCover = str;
    }

    public String getIndexCoverPrefix() {
        return this.indexCoverPrefix;
    }

    public void setIndexCoverPrefix(String str) {
        this.indexCoverPrefix = str;
    }

    public String getRuleTag() {
        return this.ruleTag;
    }

    public void setRuleTag(String str) {
        this.ruleTag = str;
    }

    public String getRuleDesc() {
        return this.ruleDesc;
    }

    public void setRuleDesc(String str) {
        this.ruleDesc = str;
    }

    public int getSkipCountIndex() {
        return this.skipCountIndex;
    }

    public void setSkipCountIndex(int i) {
        this.skipCountIndex = i;
    }

    public int getSkipCountSearch() {
        return this.skipCountSearch;
    }

    public void setSkipCountSearch(int i) {
        this.skipCountSearch = i;
    }

    public String getWebSearchListUrl() {
        return this.webSearchListUrl;
    }

    public void setWebSearchListUrl(String str) {
        this.webSearchListUrl = str;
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

    public int getSerialNumber() {
        return this.serialNumber;
    }

    public void setSerialNumber(int i) {
        this.serialNumber = i;
    }

    public int getVersion() {
        return this.version;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public String getWebIndexListUrl() {
        return this.webIndexListUrl;
    }

    public void setWebIndexListUrl(String str) {
        this.webIndexListUrl = str;
    }
}

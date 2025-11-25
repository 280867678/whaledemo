package me.tvspark.data.sql;

import java.io.Serializable;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class WebSourceLiveData extends LitePalSupport implements Serializable, Cloneable {
    private int serialNumber;
    private int version;
    private String webSourceBaseUrl = "";
    private String webSourceSiteName = "";
    private String httpUserAgent = "";
    private boolean allGeted = false;
    private String chartsetName = "";
    private String ruleChannelList = "";
    private String ruleChildList = "";
    private String channelUrlPrefix = "";
    private String ruleChannelUrl = "";
    private String ruleChannelName = "";
    private String ruleChildUrl = "";
    private String ruleChildName = "";

    public String getRuleChildUrl() {
        return this.ruleChildUrl;
    }

    public void setRuleChildUrl(String str) {
        this.ruleChildUrl = str;
    }

    public String getRuleChildName() {
        return this.ruleChildName;
    }

    public void setRuleChildName(String str) {
        this.ruleChildName = str;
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

    public boolean isAllGeted() {
        return this.allGeted;
    }

    public void setAllGeted(boolean z) {
        this.allGeted = z;
    }

    public String getChartsetName() {
        return this.chartsetName;
    }

    public void setChartsetName(String str) {
        this.chartsetName = str;
    }

    public String getRuleChannelList() {
        return this.ruleChannelList;
    }

    public void setRuleChannelList(String str) {
        this.ruleChannelList = str;
    }

    public String getRuleChildList() {
        return this.ruleChildList;
    }

    public void setRuleChildList(String str) {
        this.ruleChildList = str;
    }

    public String getChannelUrlPrefix() {
        return this.channelUrlPrefix;
    }

    public void setChannelUrlPrefix(String str) {
        this.channelUrlPrefix = str;
    }

    public String getRuleChannelUrl() {
        return this.ruleChannelUrl;
    }

    public void setRuleChannelUrl(String str) {
        this.ruleChannelUrl = str;
    }

    public String getRuleChannelName() {
        return this.ruleChannelName;
    }

    public void setRuleChannelName(String str) {
        this.ruleChannelName = str;
    }
}

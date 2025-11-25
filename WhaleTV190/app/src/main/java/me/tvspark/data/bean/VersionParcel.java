package me.tvspark.data.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class VersionParcel implements Serializable {
    private int needUpdateWebsourceApkVersion;
    private int ruleCategoryVersion;
    private int ruleDownloadVersion;
    private int ruleIndexVersion;
    private int ruleLiveVersion;
    private int ruleSeasonVersion;
    private String latestVersionName = "";
    private int latestVersionCode = 0;
    private String downloadUrl = "";
    private String shareUrl = "";
    private String changelog = "";
    private int ad_type = 0;
    private int data_type = 0;
    private String data_url = "";
    private String data_pic = "";
    private String hostIndex = "";
    private String vpUrl = "";
    private List<String> bWords = new ArrayList();
    private int nFlag = 0;
    private String nContent = "";
    private String noticeUrl = "";
    private String nType = "wok";
    private boolean isGoWebPlay = false;
    private String mianze = "";

    public String getMianze() {
        return this.mianze;
    }

    public void setMianze(String str) {
        this.mianze = str;
    }

    public int getNeedUpdateWebsourceApkVersion() {
        return this.needUpdateWebsourceApkVersion;
    }

    public void setNeedUpdateWebsourceApkVersion(int i) {
        this.needUpdateWebsourceApkVersion = i;
    }

    public String getData_url() {
        return this.data_url;
    }

    public void setData_url(String str) {
        this.data_url = str;
    }

    public String getData_pic() {
        return this.data_pic;
    }

    public void setData_pic(String str) {
        this.data_pic = str;
    }

    public int getData_type() {
        return this.data_type;
    }

    public void setData_type(int i) {
        this.data_type = i;
    }

    public String getNoticeUrl() {
        return this.noticeUrl;
    }

    public void setNoticeUrl(String str) {
        this.noticeUrl = str;
    }

    public String getLatestVersionName() {
        return this.latestVersionName;
    }

    public void setLatestVersionName(String str) {
        this.latestVersionName = str;
    }

    public int getLatestVersionCode() {
        return this.latestVersionCode;
    }

    public void setLatestVersionCode(int i) {
        this.latestVersionCode = i;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public String getChangelog() {
        return this.changelog;
    }

    public void setChangelog(String str) {
        this.changelog = str;
    }

    public int getAd_type() {
        return this.ad_type;
    }

    public void setAd_type(int i) {
        this.ad_type = i;
    }

    public String getHostIndex() {
        return this.hostIndex;
    }

    public void setHostIndex(String str) {
        this.hostIndex = str;
    }

    public String getVpUrl() {
        return this.vpUrl;
    }

    public void setVpUrl(String str) {
        this.vpUrl = str;
    }

    public List<String> getbWords() {
        return this.bWords;
    }

    public void setbWords(List<String> list) {
        this.bWords = list;
    }

    public int getnFlag() {
        return this.nFlag;
    }

    public void setnFlag(int i) {
        this.nFlag = i;
    }

    public String getnContent() {
        return this.nContent;
    }

    public void setnContent(String str) {
        this.nContent = str;
    }

    public String getnType() {
        return this.nType;
    }

    public void setnType(String str) {
        this.nType = str;
    }

    public boolean isGoWebPlay() {
        return this.isGoWebPlay;
    }

    public void setGoWebPlay(boolean z) {
        this.isGoWebPlay = z;
    }

    public int getRuleIndexVersion() {
        return this.ruleIndexVersion;
    }

    public void setRuleIndexVersion(int i) {
        this.ruleIndexVersion = i;
    }

    public int getRuleCategoryVersion() {
        return this.ruleCategoryVersion;
    }

    public void setRuleCategoryVersion(int i) {
        this.ruleCategoryVersion = i;
    }

    public int getRuleSeasonVersion() {
        return this.ruleSeasonVersion;
    }

    public void setRuleSeasonVersion(int i) {
        this.ruleSeasonVersion = i;
    }

    public int getRuleDownloadVersion() {
        return this.ruleDownloadVersion;
    }

    public void setRuleDownloadVersion(int i) {
        this.ruleDownloadVersion = i;
    }

    public int getRuleLiveVersion() {
        return this.ruleLiveVersion;
    }

    public void setRuleLiveVersion(int i) {
        this.ruleLiveVersion = i;
    }
}

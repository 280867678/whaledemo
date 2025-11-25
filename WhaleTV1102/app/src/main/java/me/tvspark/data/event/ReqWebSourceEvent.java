package me.tvspark.data.event;

public class ReqWebSourceEvent extends BaseEvent {
    public boolean isSuccess;
    public String urlWebSource;
    public String webSiteName;

    public ReqWebSourceEvent(String str, String str2, boolean z) {
        this.urlWebSource = str;
        this.isSuccess = z;
        this.webSiteName = str2;
    }

    public String getUrlWebSource() {
        return this.urlWebSource;
    }

    public String getWebSiteName() {
        return this.webSiteName;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public void setSuccess(boolean z) {
        this.isSuccess = z;
    }

    public void setUrlWebSource(String str) {
        this.urlWebSource = str;
    }

    public void setWebSiteName(String str) {
        this.webSiteName = str;
    }
}

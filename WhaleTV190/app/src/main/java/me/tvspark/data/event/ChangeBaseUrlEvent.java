package me.tvspark.data.event;

/* loaded from: classes.dex */
public class ChangeBaseUrlEvent extends BaseEvent {
    private String webSourceBaseUrl;
    public String webSourceSiteName;

    public ChangeBaseUrlEvent(String str, String str2) {
        this.webSourceBaseUrl = "";
        this.webSourceSiteName = "";
        this.webSourceBaseUrl = str;
        this.webSourceSiteName = str2;
    }
}

package me.tvspark.data.event;

/* loaded from: classes.dex */
public class ReqWebSourceEvent extends BaseEvent {
    public String Fx;
    public String Fy;
    public boolean isSuccess;

    public ReqWebSourceEvent(String str, String str2, boolean z) {
        this.Fx = str;
        this.isSuccess = z;
        this.Fy = str2;
    }
}

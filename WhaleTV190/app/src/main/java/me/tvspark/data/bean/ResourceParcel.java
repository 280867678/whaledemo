package me.tvspark.data.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.qq.e.ads.nativ.NativeExpressADView;
import java.io.Serializable;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class ResourceParcel extends LitePalSupport implements Parcelable, Serializable {
    public static final Parcelable.Creator<ResourceParcel> CREATOR = new Parcelable.Creator<ResourceParcel>() { // from class: me.tvspark.data.bean.ResourceParcel.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ ResourceParcel[] newArray(int i) {
            return new ResourceParcel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ResourceParcel createFromParcel(Parcel parcel) {
            return new ResourceParcel(parcel);
        }
    };
    private String coverUrl;
    private String desc;
    public boolean isADPos;
    private String link;
    public transient NativeExpressADView nativeExpressADView;
    private String number;
    private String score;
    private String tag;
    private String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public String getNumber() {
        return this.number;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public String getLink() {
        return this.link;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public String getScore() {
        return this.score;
    }

    public void setScore(String str) {
        this.score = str;
    }

    public boolean isADPos() {
        return this.isADPos;
    }

    public void setADPos(boolean z) {
        this.isADPos = z;
    }

    public NativeExpressADView getNativeExpressADView() {
        return this.nativeExpressADView;
    }

    public void setNativeExpressADView(NativeExpressADView nativeExpressADView) {
        this.nativeExpressADView = nativeExpressADView;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.coverUrl);
        parcel.writeString(this.number);
        parcel.writeString(this.link);
        parcel.writeString(this.tag);
        parcel.writeString(this.score);
        parcel.writeByte(this.isADPos ? (byte) 1 : (byte) 0);
    }

    public ResourceParcel() {
        this.title = "";
        this.coverUrl = "";
        this.number = "";
        this.link = "";
        this.tag = "";
        this.score = "";
        this.desc = "";
        this.isADPos = false;
    }

    protected ResourceParcel(Parcel parcel) {
        this.title = "";
        this.coverUrl = "";
        this.number = "";
        this.link = "";
        this.tag = "";
        this.score = "";
        this.desc = "";
        this.isADPos = false;
        this.title = parcel.readString();
        this.coverUrl = parcel.readString();
        this.number = parcel.readString();
        this.link = parcel.readString();
        this.tag = parcel.readString();
        this.score = parcel.readString();
        this.isADPos = parcel.readByte() != 0;
    }

    public String toString() {
        return "ResourceParcel{title='" + this.title + "', coverUrl='" + this.coverUrl + "', number='" + this.number + "', link='" + this.link + "', tag='" + this.tag + "', score='" + this.score + "', desc='" + this.desc + "'}";
    }
}

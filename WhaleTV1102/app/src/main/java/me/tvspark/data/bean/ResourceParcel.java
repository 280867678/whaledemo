package me.tvspark.data.bean;

import android.os.Parcel;
import android.os.Parcelable;

import org.litepal.crud.LitePalSupport;

import java.io.Serializable;

public class ResourceParcel extends LitePalSupport implements Serializable, Parcelable{
    public static final Creator<ResourceParcel> CREATOR = new Creator<ResourceParcel>() {
        /* class me.tvspark.data.bean.ResourceParcel.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public ResourceParcel createFromParcel(Parcel parcel) {
            return new ResourceParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ResourceParcel[] newArray(int i) {
            return new ResourceParcel[i];
        }
    };
    public String coverUrl;
    public String desc;
    public boolean isADPos;
    public String link;
//    public transient NativeExpressADView nativeExpressADView;
    public String number;
    public String score;
    public String tag;
    public String title;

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

    public ResourceParcel(Parcel parcel) {
        this.title = "";
        this.coverUrl = "";
        this.number = "";
        this.link = "";
        this.tag = "";
        this.score = "";
        this.desc = "";
        boolean z = false;
        this.isADPos = false;
        this.title = parcel.readString();
        this.coverUrl = parcel.readString();
        this.number = parcel.readString();
        this.link = parcel.readString();
        this.tag = parcel.readString();
        this.score = parcel.readString();
        this.isADPos = parcel.readByte() != 0 ? true : z;
    }

    public int describeContents() {
        return 0;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getLink() {
        return this.link;
    }

//    public NativeExpressADView getNativeExpressADView() {
//        return this.nativeExpressADView;
//    }

    public String getNumber() {
        return this.number;
    }

    public String getScore() {
        return this.score;
    }

    public String getTag() {
        return this.tag;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isADPos() {
        return this.isADPos;
    }

    public void setADPos(boolean z) {
        this.isADPos = z;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setLink(String str) {
        this.link = str;
    }

//    public void setNativeExpressADView(NativeExpressADView nativeExpressADView2) {
//        this.nativeExpressADView = nativeExpressADView2;
//    }

    public void setNumber(String str) {
        this.number = str;
    }

    public void setScore(String str) {
        this.score = str;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        StringBuilder SSSww = new StringBuilder();
        SSSww.append("ResourceParcel{title='");
        SSSww.append(this.title);
        SSSww.append('\'');
        SSSww.append(", coverUrl='");
        SSSww.append(this.coverUrl);
        SSSww.append('\'');
        SSSww.append(", number='");
        SSSww.append(this.number);
        SSSww.append('\'');
        SSSww.append(", link='");
        SSSww.append(this.link);
        SSSww.append('\'');
        SSSww.append(", tag='");
        SSSww.append(this.tag);
        SSSww.append('\'');
        SSSww.append(", score='");
        SSSww.append(this.score);
        SSSww.append('\'');
        SSSww.append(", desc='");
        SSSww.append(this.desc);
        SSSww.append('\'');
        SSSww.append('}');
        return SSSww.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.coverUrl);
        parcel.writeString(this.number);
        parcel.writeString(this.link);
        parcel.writeString(this.tag);
        parcel.writeString(this.score);
        parcel.writeByte(this.isADPos ? (byte) 1 : 0);
    }
}

package me.tvspark.data.bean;

import android.os.Parcel;
import android.os.Parcelable;

import org.litepal.crud.LitePalSupport;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class VideoParcel extends LitePalSupport implements Serializable, Parcelable{
    public static final Creator<VideoParcel> CREATOR = new Creator<VideoParcel>() {
        /* class me.tvspark.data.bean.VideoParcel.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public VideoParcel createFromParcel(Parcel parcel) {
            return new VideoParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public VideoParcel[] newArray(int i) {
            return new VideoParcel[i];
        }
    };
    public String actor;
    public List<GenreParcel> areaList;
    public int[] categotyListId;
    public String[] categotyListName;
    public String coverUrl;
    public boolean isADPos;
    public boolean isCategory;
    public String link;
//    public transient NativeExpressADView nativeExpressADView;
    public String number;
    public String title;
    public List<GenreParcel> typeList;
    public List<GenreParcel> yearList;

    public VideoParcel() {
        this.title = "";
        this.coverUrl = "";
        this.number = "";
        this.link = "";
        this.actor = "";
        this.isADPos = false;
        this.isCategory = false;
        this.categotyListId = new int[0];
        this.categotyListName = new String[0];
        this.typeList = new ArrayList();
        this.areaList = new ArrayList();
        this.yearList = new ArrayList();
    }

    public VideoParcel(Parcel parcel) {
        this.title = "";
        this.coverUrl = "";
        this.number = "";
        this.link = "";
        this.actor = "";
        boolean z = false;
        this.isADPos = false;
        this.isCategory = false;
        this.categotyListId = new int[0];
        this.categotyListName = new String[0];
        this.typeList = new ArrayList();
        this.areaList = new ArrayList();
        this.yearList = new ArrayList();
        this.title = parcel.readString();
        this.coverUrl = parcel.readString();
        this.number = parcel.readString();
        this.link = parcel.readString();
        this.actor = parcel.readString();
        this.isADPos = parcel.readByte() != 0;
        this.isCategory = parcel.readByte() != 0 ? true : z;
        this.categotyListId = parcel.createIntArray();
        this.categotyListName = parcel.createStringArray();
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoParcel)) {
            return false;
        }
        VideoParcel videoParcel = (VideoParcel) obj;
        if (this.isADPos == videoParcel.isADPos && this.isCategory == videoParcel.isCategory && this.title.equals(videoParcel.title) && this.coverUrl.equals(videoParcel.coverUrl) && this.number.equals(videoParcel.number) && this.link.equals(videoParcel.link)) {
            return this.actor.equals(videoParcel.actor);
        }
        return false;
    }

    public String getActor() {
        return this.actor;
    }

    public List<GenreParcel> getAreaList() {
        return this.areaList;
    }

    public int[] getCategotyListId() {
        return this.categotyListId;
    }

    public String[] getCategotyListName() {
        return this.categotyListName;
    }

    public String getCoverUrl() {
        return this.coverUrl;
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

    public String getTitle() {
        return this.title;
    }

    public List<GenreParcel> getTypeList() {
        return this.typeList;
    }

    public List<GenreParcel> getYearList() {
        return this.yearList;
    }

    public int hashCode() {
//        return (str.hashCode() + i) * i2;

        int c = (this.coverUrl.hashCode()+ (this.title.hashCode() * 31))* 31;
        int b = (this.number.hashCode()+ c)* 31;
        int a= (this.link.hashCode()+ b)* 31;


//        c = RRR1.SSSw(this.coverUrl, this.title.hashCode() * 31, 31)
//        b = RRR1.SSSw(this.number, c, 31)
//       a= RRR1.SSSw(this.link, b, 31);
        return ((((this.actor.hashCode()+ a)* 31) + (this.isADPos ? 1 : 0)) * 31) + (this.isCategory ? 1 : 0);
    }

    public boolean isADPos() {
        return this.isADPos;
    }

    public boolean isCategory() {
        return this.isCategory;
    }

    public void setADPos(boolean z) {
        this.isADPos = z;
    }

    public void setActor(String str) {
        this.actor = str;
    }

    public void setAreaList(List<GenreParcel> list) {
        this.areaList = list;
    }

    public void setCategory(boolean z) {
        this.isCategory = z;
    }

    public void setCategotyListId(int[] iArr) {
        this.categotyListId = iArr;
    }

    public void setCategotyListName(String[] strArr) {
        this.categotyListName = strArr;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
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

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTypeList(List<GenreParcel> list) {
        this.typeList = list;
    }

    public void setYearList(List<GenreParcel> list) {
        this.yearList = list;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.coverUrl);
        parcel.writeString(this.number);
        parcel.writeString(this.link);
        parcel.writeString(this.actor);
        parcel.writeByte(this.isADPos ? (byte) 1 : 0);
        parcel.writeByte(this.isCategory ? (byte) 1 : 0);
        parcel.writeIntArray(this.categotyListId);
        parcel.writeStringArray(this.categotyListName);
    }
}

package me.tvspark.data.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.qq.e.ads.nativ.NativeExpressADView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class VideoParcel extends LitePalSupport implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoParcel> CREATOR = new Parcelable.Creator<VideoParcel>() { // from class: me.tvspark.data.bean.VideoParcel.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ VideoParcel[] newArray(int i) {
            return new VideoParcel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ VideoParcel createFromParcel(Parcel parcel) {
            return new VideoParcel(parcel);
        }
    };
    private String actor;
    public List<GenreParcel> areaList;
    public int[] categotyListId;
    public String[] categotyListName;
    private String coverUrl;
    public boolean isADPos;
    public boolean isCategory;
    private String link;
    public transient NativeExpressADView nativeExpressADView;
    private String number;
    private String title;
    private String type;
    public List<GenreParcel> typeList;
    public int videoType;
    public List<GenreParcel> yearList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<GenreParcel> getTypeList() {
        return this.typeList;
    }

    public void setTypeList(List<GenreParcel> list) {
        this.typeList = list;
    }

    public List<GenreParcel> getAreaList() {
        return this.areaList;
    }

    public void setAreaList(List<GenreParcel> list) {
        this.areaList = list;
    }

    public List<GenreParcel> getYearList() {
        return this.yearList;
    }

    public void setYearList(List<GenreParcel> list) {
        this.yearList = list;
    }

    public NativeExpressADView getNativeExpressADView() {
        return this.nativeExpressADView;
    }

    public void setNativeExpressADView(NativeExpressADView nativeExpressADView) {
        this.nativeExpressADView = nativeExpressADView;
    }

    public int getVideoType() {
        return this.videoType;
    }

    public void setVideoType(int i) {
        this.videoType = i;
    }

    public int[] getCategotyListId() {
        return this.categotyListId;
    }

    public void setCategotyListId(int[] iArr) {
        this.categotyListId = iArr;
    }

    public String[] getCategotyListName() {
        return this.categotyListName;
    }

    public void setCategotyListName(String[] strArr) {
        this.categotyListName = strArr;
    }

    public boolean isCategory() {
        return this.isCategory;
    }

    public void setCategory(boolean z) {
        this.isCategory = z;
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

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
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

    public String getActor() {
        return this.actor;
    }

    public void setActor(String str) {
        this.actor = str;
    }

    public boolean isADPos() {
        return this.isADPos;
    }

    public void setADPos(boolean z) {
        this.isADPos = z;
    }

    public VideoParcel() {
        this.title = "";
        this.coverUrl = "";
        this.type = "";
        this.number = "";
        this.link = "";
        this.actor = "";
        this.videoType = 2;
        this.isADPos = false;
        this.isCategory = false;
        this.categotyListId = new int[0];
        this.categotyListName = new String[0];
        this.typeList = new ArrayList();
        this.areaList = new ArrayList();
        this.yearList = new ArrayList();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.coverUrl);
        parcel.writeString(this.type);
        parcel.writeString(this.number);
        parcel.writeString(this.link);
        parcel.writeString(this.actor);
        parcel.writeInt(this.videoType);
        parcel.writeByte(this.isADPos ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCategory ? (byte) 1 : (byte) 0);
        parcel.writeIntArray(this.categotyListId);
        parcel.writeStringArray(this.categotyListName);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoParcel) {
            VideoParcel videoParcel = (VideoParcel) obj;
            if (this.videoType == videoParcel.videoType && this.isADPos == videoParcel.isADPos && this.isCategory == videoParcel.isCategory && this.title.equals(videoParcel.title) && this.coverUrl.equals(videoParcel.coverUrl) && this.type.equals(videoParcel.type) && this.number.equals(videoParcel.number) && this.link.equals(videoParcel.link)) {
                return this.actor.equals(videoParcel.actor);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((this.title.hashCode() * 31) + this.coverUrl.hashCode()) * 31) + this.type.hashCode()) * 31) + this.number.hashCode()) * 31) + this.link.hashCode()) * 31) + this.actor.hashCode()) * 31) + this.videoType) * 31) + (this.isADPos ? 1 : 0)) * 31) + (this.isCategory ? 1 : 0);
    }

    protected VideoParcel(Parcel parcel) {
        this.title = "";
        this.coverUrl = "";
        this.type = "";
        this.number = "";
        this.link = "";
        this.actor = "";
        this.videoType = 2;
        this.isADPos = false;
        this.isCategory = false;
        this.categotyListId = new int[0];
        this.categotyListName = new String[0];
        this.typeList = new ArrayList();
        this.areaList = new ArrayList();
        this.yearList = new ArrayList();
        this.title = parcel.readString();
        this.coverUrl = parcel.readString();
        this.type = parcel.readString();
        this.number = parcel.readString();
        this.link = parcel.readString();
        this.actor = parcel.readString();
        this.videoType = parcel.readInt();
        this.isADPos = parcel.readByte() != 0;
        this.isCategory = parcel.readByte() != 0;
        this.categotyListId = parcel.createIntArray();
        this.categotyListName = parcel.createStringArray();
    }
}

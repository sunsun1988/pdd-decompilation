package com.xunmeng.pinduoduo.timeline.extension.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class AlbumMediaInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AlbumMediaInfo> CREATOR = new Parcelable.Creator<AlbumMediaInfo>() { // from class: com.xunmeng.pinduoduo.timeline.extension.entity.AlbumMediaInfo.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public AlbumMediaInfo createFromParcel(Parcel parcel) {
            return new AlbumMediaInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public AlbumMediaInfo[] newArray(int i) {
            return new AlbumMediaInfo[i];
        }
    };
    @SerializedName("date_modified")
    private long dateModified;
    @SerializedName("id")
    private long imageId;
    @SerializedName("type")
    private String mimeType;
    @SerializedName("model_version")
    private int modelVersion;
    @SerializedName("path")
    private String path;
    @SerializedName("tags")
    private List<String> tags;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AlbumMediaInfo albumMediaInfo = (AlbumMediaInfo) obj;
        return this.modelVersion == albumMediaInfo.modelVersion && this.imageId == albumMediaInfo.imageId && this.dateModified == albumMediaInfo.dateModified && q.a(this.tags, albumMediaInfo.tags) && q.a(this.path, albumMediaInfo.path) && q.a(this.mimeType, albumMediaInfo.mimeType);
    }

    public int hashCode() {
        return q.c(this.tags, Integer.valueOf(this.modelVersion), this.path, Long.valueOf(this.imageId), Long.valueOf(this.dateModified), this.mimeType);
    }

    public String toString() {
        return "AlbumMediaInfo{tags=" + this.tags + ", modelVersion=" + this.modelVersion + ", path='" + this.path + "', imageId=" + this.imageId + ", dateModified=" + this.dateModified + ", mimeType='" + this.mimeType + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.tags);
        parcel.writeInt(this.modelVersion);
        parcel.writeString(this.path);
        parcel.writeLong(this.imageId);
        parcel.writeLong(this.dateModified);
        parcel.writeString(this.mimeType);
    }

    protected AlbumMediaInfo(Parcel parcel) {
        this.tags = parcel.createStringArrayList();
        this.modelVersion = parcel.readInt();
        this.path = parcel.readString();
        this.imageId = parcel.readLong();
        this.dateModified = parcel.readLong();
        this.mimeType = parcel.readString();
    }

    public void setDateModified(long j) {
        this.dateModified = j;
    }

    public void setImageId(long j) {
        this.imageId = j;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public void setModelVersion(int i) {
        this.modelVersion = i;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setTags(List<String> list) {
        this.tags = list;
    }

    public AlbumMediaInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getDateModified() {
        return this.dateModified;
    }

    public long getImageId() {
        return this.imageId;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public int getModelVersion() {
        return this.modelVersion;
    }

    public String getPath() {
        return this.path;
    }

    public List<String> getTags() {
        return this.tags;
    }
}

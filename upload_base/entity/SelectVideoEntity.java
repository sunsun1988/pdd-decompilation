package com.xunmeng.pinduoduo.upload_base.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.efix.d;
import com.android.efix.e;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SelectVideoEntity implements Parcelable {
    public static final Parcelable.Creator<SelectVideoEntity> CREATOR = new Parcelable.Creator<SelectVideoEntity>() { // from class: com.xunmeng.pinduoduo.upload_base.entity.SelectVideoEntity.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f25151a;

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public SelectVideoEntity createFromParcel(Parcel parcel) {
            e c = d.c(new Object[]{parcel}, this, f25151a, false, 17950);
            if (c.f1422a) {
                return (SelectVideoEntity) c.b;
            }
            return new SelectVideoEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c */
        public SelectVideoEntity[] newArray(int i) {
            return new SelectVideoEntity[i];
        }
    };
    public static com.android.efix.a efixTag;
    protected String editParentPath;
    protected String musicId;
    protected String path;
    protected String videoOriginalPath;
    protected long videoTime;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (d.c(new Object[]{parcel, new Integer(i)}, this, efixTag, false, 17951).f1422a) {
            return;
        }
        parcel.writeString(this.path);
        parcel.writeLong(this.videoTime);
        parcel.writeString(this.musicId);
        parcel.writeString(this.editParentPath);
        parcel.writeString(this.videoOriginalPath);
    }

    private SelectVideoEntity(Parcel parcel) {
        this.path = parcel.readString();
        this.videoTime = parcel.readLong();
        this.musicId = parcel.readString();
        this.editParentPath = parcel.readString();
        this.videoOriginalPath = parcel.readString();
    }

    public SelectVideoEntity(String str, long j) {
        this.path = str;
        this.videoTime = j;
    }

    public SelectVideoEntity(String str, long j, String str2) {
        this.path = str;
        this.videoTime = j;
        this.musicId = str2;
    }

    public void setEditParentPath(String str) {
        this.editParentPath = str;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setVideoOriginalPath(String str) {
        this.videoOriginalPath = str;
    }

    public void setVideoTime(long j) {
        this.videoTime = j;
    }

    public SelectVideoEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getEditParentPath() {
        return this.editParentPath;
    }

    public String getMusicId() {
        return this.musicId;
    }

    public String getPath() {
        return this.path;
    }

    public String getVideoOriginalPath() {
        return this.videoOriginalPath;
    }

    public long getVideoTime() {
        return this.videoTime;
    }
}

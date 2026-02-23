package com.xunmeng.pinduoduo.timeline.extension.entity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ImageEntity implements Parcelable {
    public static final Parcelable.Creator<ImageEntity> CREATOR = new Parcelable.Creator<ImageEntity>() { // from class: com.xunmeng.pinduoduo.timeline.extension.entity.ImageEntity.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ImageEntity createFromParcel(Parcel parcel) {
            return new ImageEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public ImageEntity[] newArray(int i) {
            return new ImageEntity[i];
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private String f23117a;
    private Uri b;
    private int c;
    private int d;
    private int e;
    private int f;
    private String g;

    public String toString() {
        return "ImageEntity{imagePath='" + this.f23117a + "', imageUri=" + this.b + ", xAxisCenter=" + this.c + ", xAxisLength=" + this.d + ", yAxisCenter=" + this.e + ", yAxisLength=" + this.f + ", tagName=" + this.g + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f23117a);
        parcel.writeParcelable(this.b, i);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeString(this.g);
    }

    protected ImageEntity(Parcel parcel) {
        this.f23117a = parcel.readString();
        this.b = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readString();
    }

    public ImageEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}

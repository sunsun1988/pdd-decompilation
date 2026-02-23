package com.xunmeng.pinduoduo.home.base.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DisplayModeInfo implements Parcelable {
    public static final Parcelable.Creator<DisplayModeInfo> CREATOR = new Parcelable.Creator<DisplayModeInfo>() { // from class: com.xunmeng.pinduoduo.home.base.entity.DisplayModeInfo.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public DisplayModeInfo createFromParcel(Parcel parcel) {
            return new DisplayModeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public DisplayModeInfo[] newArray(int i) {
            return new DisplayModeInfo[i];
        }
    };
    public static final int GRAY_MODE = 1;
    public static final int NORMAL_MODE = 0;
    @SerializedName("end_time")
    private long end_time;
    @SerializedName("gray_goods_count")
    private int grayGoodsCount;
    @SerializedName("start_time")
    private long start_time;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.start_time);
        parcel.writeLong(this.end_time);
        parcel.writeInt(this.grayGoodsCount);
    }

    protected DisplayModeInfo(Parcel parcel) {
        this.start_time = parcel.readLong();
        this.end_time = parcel.readLong();
        this.grayGoodsCount = parcel.readInt();
    }

    public boolean isRightTime() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis >= this.start_time && currentTimeMillis < this.end_time) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getEndTime() {
        return this.end_time;
    }

    public int getGrayGoodsCount() {
        return this.grayGoodsCount;
    }

    public long getStartTime() {
        return this.start_time;
    }
}

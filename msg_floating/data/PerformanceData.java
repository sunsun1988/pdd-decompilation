package com.xunmeng.pinduoduo.msg_floating.data;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PerformanceData implements Parcelable {
    public static final Parcelable.Creator<PerformanceData> CREATOR = new Parcelable.Creator<PerformanceData>() { // from class: com.xunmeng.pinduoduo.msg_floating.data.PerformanceData.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public PerformanceData createFromParcel(Parcel parcel) {
            return new PerformanceData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public PerformanceData[] newArray(int i) {
            return new PerformanceData[i];
        }
    };
    private long clickTime;
    private long dismissTime;
    private boolean preloadMainProcess;
    private boolean preloadMainProcessSuccess;
    private boolean preloadTemplate;
    private long receiveDataTime;
    private long renderEndTime;
    private long renderStartTime;
    private long triggerShowTime;

    public String toString() {
        return "PerformanceData{receiveDataTime=" + this.receiveDataTime + ", triggerShowTime=" + this.triggerShowTime + ", renderStartTime=" + this.renderStartTime + ", renderEndTime=" + this.renderEndTime + ", clickTime=" + this.clickTime + ", dismissTime=" + this.dismissTime + ", preloadMainProcess=" + this.preloadMainProcess + ", preloadMainProcessSuccess=" + this.preloadMainProcessSuccess + ", preloadTemplate=" + this.preloadTemplate + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.receiveDataTime);
        parcel.writeLong(this.triggerShowTime);
        parcel.writeLong(this.renderStartTime);
        parcel.writeLong(this.renderEndTime);
        parcel.writeLong(this.clickTime);
        parcel.writeLong(this.dismissTime);
        parcel.writeByte(this.preloadMainProcess ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.preloadMainProcessSuccess ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.preloadTemplate ? (byte) 1 : (byte) 0);
    }

    protected PerformanceData(Parcel parcel) {
        boolean z;
        boolean z2;
        this.receiveDataTime = parcel.readLong();
        this.triggerShowTime = parcel.readLong();
        this.renderStartTime = parcel.readLong();
        this.renderEndTime = parcel.readLong();
        this.clickTime = parcel.readLong();
        this.dismissTime = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.preloadMainProcess = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.preloadMainProcessSuccess = z2;
        this.preloadTemplate = parcel.readByte() != 0;
    }

    public void setClickTime(long j) {
        this.clickTime = j;
    }

    public void setDismissTime(long j) {
        this.dismissTime = j;
    }

    public void setPreloadMainProcess(boolean z) {
        this.preloadMainProcess = z;
    }

    public void setPreloadMainProcessSuccess(boolean z) {
        this.preloadMainProcessSuccess = z;
    }

    public void setPreloadTemplate(boolean z) {
        this.preloadTemplate = z;
    }

    public void setReceiveDataTime(long j) {
        this.receiveDataTime = j;
    }

    public void setRenderEndTime(long j) {
        this.renderEndTime = j;
    }

    public void setRenderStartTime(long j) {
        this.renderStartTime = j;
    }

    public void setTriggerShowTime(long j) {
        this.triggerShowTime = j;
    }

    public PerformanceData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getClickTime() {
        return this.clickTime;
    }

    public long getDismissTime() {
        return this.dismissTime;
    }

    public long getReceiveDataTime() {
        return this.receiveDataTime;
    }

    public long getRenderEndTime() {
        return this.renderEndTime;
    }

    public long getRenderStartTime() {
        return this.renderStartTime;
    }

    public long getTriggerShowTime() {
        return this.triggerShowTime;
    }

    public boolean isPreloadMainProcess() {
        return this.preloadMainProcess;
    }

    public boolean isPreloadMainProcessSuccess() {
        return this.preloadMainProcessSuccess;
    }

    public boolean isPreloadTemplate() {
        return this.preloadTemplate;
    }
}

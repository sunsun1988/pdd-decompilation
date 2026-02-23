package com.xunmeng.pinduoduo.event.config;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EventDomainConfig implements Parcelable {
    public static final Parcelable.Creator<EventDomainConfig> CREATOR = new Parcelable.Creator<EventDomainConfig>() { // from class: com.xunmeng.pinduoduo.event.config.EventDomainConfig.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public EventDomainConfig createFromParcel(Parcel parcel) {
            return new EventDomainConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public EventDomainConfig[] newArray(int i) {
            return new EventDomainConfig[i];
        }
    };
    private static final int DEFAULT_FLUSH_INTERVAL = 1000;
    public static final int ENCRYPT_NONE = 0;
    public static final int ENCRYPT_ONLY = 2;
    public static final int ENCRYPT_WITH_DEGRADE = 1;
    private a customFlushIntervalControl;
    private int encryptLevel;
    private int flushBulkSize;
    private Bundle flushInterval;
    private boolean gzipEnabled;
    private boolean httpsEnabled;
    private boolean isDeprecated;
    private int maxFlushInterval;
    private int memCacheLimit;
    private String redirectUrl;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        int a(int i, int i2);

        int b(int i, int i2);

        boolean c();
    }

    public int getFlushInterval(int i) {
        Bundle bundle = this.flushInterval;
        if (bundle != null && bundle.containsKey(String.valueOf(i))) {
            return this.flushInterval.getInt(String.valueOf(i));
        }
        return getDefaultFlushInterval(i);
    }

    public String toString() {
        return "EventDomainConfig{gzipEnabled=" + this.gzipEnabled + ", httpsEnabled=" + this.httpsEnabled + ", memCacheLimit=" + this.memCacheLimit + ", flushBulkSize=" + this.flushBulkSize + ", flushInterval=" + this.flushInterval + ", maxFlushInterval=" + this.maxFlushInterval + ", isDeprecated=" + this.isDeprecated + ", redirectUrl='" + this.redirectUrl + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.gzipEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.httpsEnabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.memCacheLimit);
        parcel.writeInt(this.flushBulkSize);
        parcel.writeBundle(this.flushInterval);
        parcel.writeInt(this.maxFlushInterval);
        parcel.writeByte(this.isDeprecated ? (byte) 1 : (byte) 0);
        parcel.writeString(this.redirectUrl);
        parcel.writeInt(this.encryptLevel);
    }

    public EventDomainConfig() {
        this.gzipEnabled = false;
        this.httpsEnabled = true;
        this.memCacheLimit = 300;
        this.flushBulkSize = 20480;
        this.maxFlushInterval = StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT;
        this.encryptLevel = 0;
    }

    protected EventDomainConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        this.gzipEnabled = false;
        this.httpsEnabled = true;
        this.memCacheLimit = 300;
        this.flushBulkSize = 20480;
        this.maxFlushInterval = StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT;
        this.encryptLevel = 0;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.gzipEnabled = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.httpsEnabled = z2;
        this.memCacheLimit = parcel.readInt();
        this.flushBulkSize = parcel.readInt();
        this.flushInterval = parcel.readBundle();
        this.maxFlushInterval = parcel.readInt();
        this.isDeprecated = parcel.readByte() != 0;
        this.redirectUrl = parcel.readString();
        this.encryptLevel = parcel.readInt();
    }

    public int getDefaultFlushInterval(int i) {
        return 1000;
    }

    public void setCustomFlushIntervalControl(a aVar) {
        this.customFlushIntervalControl = aVar;
    }

    public void setDeprecated(boolean z) {
        this.isDeprecated = z;
    }

    public void setEncryptLevel(int i) {
        this.encryptLevel = i;
    }

    public void setFlushBulkSize(int i) {
        this.flushBulkSize = i;
    }

    public void setFlushInterval(Bundle bundle) {
        this.flushInterval = bundle;
    }

    public void setGzipEnabled(boolean z) {
        this.gzipEnabled = z;
    }

    public void setHttpsEnabled(boolean z) {
        this.httpsEnabled = z;
    }

    public void setMaxFlushInterval(int i) {
        this.maxFlushInterval = i;
    }

    public void setMemCacheLimit(int i) {
        this.memCacheLimit = i;
    }

    public void setRedirectUrl(String str) {
        this.redirectUrl = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public a getCustomFlushIntervalControl() {
        return this.customFlushIntervalControl;
    }

    public int getEncryptLevel() {
        return this.encryptLevel;
    }

    public int getFlushBulkSize() {
        return this.flushBulkSize;
    }

    public int getMaxFlushInterval() {
        return this.maxFlushInterval;
    }

    public int getMemCacheLimit() {
        return this.memCacheLimit;
    }

    public String getRedirectUrl() {
        return this.redirectUrl;
    }

    public boolean isDeprecated() {
        return this.isDeprecated;
    }

    public boolean isGzipEnabled() {
        return this.gzipEnabled;
    }

    public boolean isHttpsEnabled() {
        return this.httpsEnabled;
    }
}

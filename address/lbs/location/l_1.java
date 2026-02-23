package com.xunmeng.pinduoduo.address.lbs.location;

import android.net.wifi.ScanResult;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l_1 implements Parcelable {
    public static final Parcelable.Creator<l_1> CREATOR = new Parcelable.Creator<l_1>() { // from class: com.xunmeng.pinduoduo.address.lbs.location.l_1.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public l_1 createFromParcel(Parcel parcel) {
            return new l_1(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public l_1[] newArray(int i) {
            return new l_1[i];
        }
    };

    /* renamed from: a  reason: collision with root package name */
    public String f6161a;
    public String b;
    public int c;
    public String d;

    public static l_1 e(ScanResult scanResult) {
        if (scanResult == null) {
            return null;
        }
        return new l_1(scanResult.SSID, scanResult.BSSID, scanResult.level);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f6161a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
    }

    protected l_1(Parcel parcel) {
        this.f6161a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readString();
    }

    public l_1(String str, String str2, int i) {
        this.f6161a = str;
        this.b = str2;
        this.c = i;
    }

    public l_1(String str, String str2, int i, String str3) {
        this(str, str2, i);
        this.d = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}

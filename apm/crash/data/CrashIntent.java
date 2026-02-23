package com.xunmeng.pinduoduo.apm.crash.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.apm.b.e;
import com.xunmeng.pinduoduo.apm.common.b.g;
import com.xunmeng.pinduoduo.apm.common.c;
import com.xunmeng.pinduoduo.apm.common.utils.b;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class CrashIntent implements Parcelable {
    public static final Parcelable.Creator<CrashIntent> CREATOR = new Parcelable.Creator<CrashIntent>() { // from class: com.xunmeng.pinduoduo.apm.crash.data.CrashIntent.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public CrashIntent createFromParcel(Parcel parcel) {
            return new CrashIntent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public CrashIntent[] newArray(int i) {
            return new CrashIntent[i];
        }
    };

    /* renamed from: a  reason: collision with root package name */
    String f6596a;
    String b;
    String c;
    String d;
    String e;
    int f;
    int g;
    long h;

    public boolean j() {
        if (this.f == 1) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeLong(this.h);
        parcel.writeString(this.f6596a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
    }

    protected CrashIntent(Parcel parcel) {
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readLong();
        this.f6596a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
    }

    public CrashIntent(String str, String str2, String str3, String str4, String str5, boolean z, int i, long j) {
        this.f = z ? 1 : 0;
        this.g = i;
        this.h = j;
        this.f6596a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public static CrashIntent m(String str, String str2) {
        g o = c.h().o();
        e p = com.xunmeng.pinduoduo.apm.crash.core.a.l().p();
        return new CrashIntent(str, str2, o.k(), com.xunmeng.pinduoduo.apm.common.protocol.a.a().h(), com.xunmeng.pinduoduo.apm.crash.a.a.e(b.c(c.h().n())), o.g(), p.a(1), p.b(1));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String i() {
        return this.f6596a;
    }

    public long k() {
        return this.h;
    }

    public int l() {
        return this.g;
    }
}

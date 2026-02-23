package com.xunmeng.pinduoduo.basekit.message;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b_0 implements Parcelable {
    public static final Parcelable.Creator<b_0> CREATOR = new Parcelable.Creator<b_0>() { // from class: com.xunmeng.pinduoduo.basekit.message.b_0.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public b_0 createFromParcel(Parcel parcel) {
            return new b_0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public b_0[] newArray(int i) {
            return new b_0[i];
        }
    };
    private String e;
    private Bundle f;

    public String toString() {
        return "Event{name='" + this.e + "', data=" + this.f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.e);
        parcel.writeBundle(this.f);
    }

    public b_0(Parcel parcel) {
        this.e = parcel.readString();
        this.f = parcel.readBundle(b_0.class.getClassLoader());
    }

    public b_0() {
    }

    public String a() {
        return this.e;
    }

    public Bundle c() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void b(String str) {
        this.e = str;
    }

    public void d(Bundle bundle) {
        this.f = bundle;
    }
}

package com.xunmeng.pinduoduo.arch.config.internal.b;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.c;
import com.xunmeng.pinduoduo.arch.config.internal.b.h_0;
import com.xunmeng.pinduoduo.arch.config.internal.e;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f_0 implements h_0.a_0 {
    public static final Parcelable.Creator<f_0> CREATOR = new Parcelable.Creator<f_0>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.b.f_0.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public f_0 createFromParcel(Parcel parcel) {
            return new f_0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public f_0[] newArray(int i) {
            return new f_0[i];
        }
    };
    private String c;
    private String d;

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    /* renamed from: b */
    public void a(e eVar) {
        if (eVar == null) {
            return;
        }
        Iterator V = l.V(eVar.r());
        while (V.hasNext()) {
            ((c) V.next()).b(this.c, this.d);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeString(this.d);
    }

    protected f_0(Parcel parcel) {
        this.c = parcel.readString();
        this.d = parcel.readString();
    }

    public f_0(String str, String str2) {
        this.c = str;
        this.d = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}

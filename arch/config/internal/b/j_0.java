package com.xunmeng.pinduoduo.arch.config.internal.b;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.GlobalListener;
import com.xunmeng.pinduoduo.arch.config.internal.b.h_0;
import com.xunmeng.pinduoduo.arch.config.internal.e;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j_0 implements h_0.a_0 {
    public static final Parcelable.Creator<j_0> CREATOR = new Parcelable.Creator<j_0>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.b.j_0.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public j_0 createFromParcel(Parcel parcel) {
            return new j_0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public j_0[] newArray(int i) {
            return new j_0[i];
        }
    };
    private String c;
    private int d;

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    /* renamed from: b */
    public void a(e eVar) {
        if (eVar != null && eVar.z() != null) {
            Iterator V = l.V(eVar.z());
            while (V.hasNext()) {
                GlobalListener globalListener = (GlobalListener) V.next();
                if (globalListener != null) {
                    globalListener.d(this.d, this.c);
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
    }

    protected j_0(Parcel parcel) {
        this.c = parcel.readString();
        this.d = parcel.readInt();
    }

    public j_0(String str, int i) {
        this.c = str;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}

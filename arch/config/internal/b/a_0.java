package com.xunmeng.pinduoduo.arch.config.internal.b;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.GlobalListener;
import com.xunmeng.pinduoduo.arch.config.internal.b.h_0;
import com.xunmeng.pinduoduo.arch.config.internal.e;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a_0 extends a implements h_0.a_0 {
    public static final Parcelable.Creator<a_0> CREATOR = new Parcelable.Creator<a_0>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.b.a_0.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a_0 createFromParcel(Parcel parcel) {
            return new a_0();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public a_0[] newArray(int i) {
            return new a_0[i];
        }
    };

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    /* renamed from: b */
    public void a(e eVar) {
        if (eVar == null) {
            return;
        }
        Iterator V = l.V(eVar.A());
        while (V.hasNext()) {
            final com.xunmeng.pinduoduo.arch.config.a aVar = (com.xunmeng.pinduoduo.arch.config.a) V.next();
            if (aVar != null) {
                c(false, new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.internal.b.a_0.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (aVar != null) {
                            Logger.logD(com.pushsdk.a.d, "\u0005\u00072n7", "0");
                            aVar.b();
                        }
                    }
                }, "RemoteConfig#ABConsumer");
            }
        }
        Iterator V2 = l.V(eVar.z());
        while (V2.hasNext()) {
            final GlobalListener globalListener = (GlobalListener) V2.next();
            if (globalListener != null) {
                c(false, new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.internal.b.a_0.3
                    @Override // java.lang.Runnable
                    public void run() {
                        globalListener.c();
                    }
                }, "RemoteConfig#globalABConsumer");
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}

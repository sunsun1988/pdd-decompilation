package com.xunmeng.pinduoduo.almighty.service;

import android.os.Parcel;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f implements cc.suitalk.ipcinvoker.extension.d {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a> f6373a;
    public boolean b;

    @Override // cc.suitalk.ipcinvoker.extension.d
    public void readFromParcel(Parcel parcel) {
        boolean z;
        this.f6373a = (com.xunmeng.almighty.bean.d) cc.suitalk.ipcinvoker.extension.e.c(parcel, com.xunmeng.almighty.service.container.a.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
    }

    @Override // cc.suitalk.ipcinvoker.extension.d
    public void writeToParcel(Parcel parcel) {
        cc.suitalk.ipcinvoker.extension.e.b(parcel, 0, this.f6373a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
    }

    public f() {
        this.f6373a = null;
        this.b = false;
    }

    public f(com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a> dVar, boolean z) {
        this.f6373a = null;
        this.b = false;
        this.f6373a = dVar;
        this.b = z;
    }
}

package com.xunmeng.pinduoduo.adapter_sdk.ab;

import com.xunmeng.core.ab.api.e;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements e {

    /* renamed from: a  reason: collision with root package name */
    private final IBotOnAbChangeListener f6045a;

    @Override // com.xunmeng.core.ab.api.e
    public void b() {
        IBotOnAbChangeListener iBotOnAbChangeListener = this.f6045a;
        if (iBotOnAbChangeListener != null) {
            iBotOnAbChangeListener.onABChanged();
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071MT", "0");
        }
    }

    public a(IBotOnAbChangeListener iBotOnAbChangeListener) {
        this.f6045a = iBotOnAbChangeListener;
    }
}

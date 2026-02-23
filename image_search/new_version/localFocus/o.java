package com.xunmeng.pinduoduo.image_search.new_version.localFocus;

import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.chat.api.foundation.c f16571a;

    @Override // java.lang.Runnable
    public void run() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073JI", "0");
        com.xunmeng.pinduoduo.chat.api.foundation.c cVar = this.f16571a;
        if (cVar != null) {
            cVar.accept(com.pushsdk.a.d);
        }
    }

    public o(com.xunmeng.pinduoduo.chat.api.foundation.c<String> cVar) {
        this.f16571a = cVar;
    }
}

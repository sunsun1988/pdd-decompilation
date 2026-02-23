package com.xunmeng.pinduoduo.timeline.service;

import com.aimi.android.common.cmt.CMTCallback;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class dv<T> extends CMTCallback<T> {
    public static boolean e = com.xunmeng.pinduoduo.social.common.util.ci.ap();

    /* renamed from: a  reason: collision with root package name */
    private final String f24842a = com.aimi.android.common.auth.b.N();

    public abstract void d(int i, T t);

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
    public void onResponseSuccess(int i, T t) {
        PLog.logI("UidSafeCallBack", "onResponseSuccess ab is " + e, "0");
        if (e && !com.aimi.android.common.auth.b.O(this.f24842a)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075p2", "0");
        } else {
            d(i, t);
        }
    }
}

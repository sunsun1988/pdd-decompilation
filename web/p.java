package com.xunmeng.pinduoduo.web;

import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class p {
    public static void a() {
        FastJsWebView fastJsWebView = new FastJsWebView(NewBaseApplication.getContext());
        long elapsedRealtime = SystemClock.elapsedRealtime();
        fastJsWebView.J(true);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075OT\u0005\u0007%s", "0", String.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        fastJsWebView.N();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075OU\u0005\u0007%s", "0", com.xunmeng.pinduoduo.fastjs.utils.m.f14942a);
    }
}

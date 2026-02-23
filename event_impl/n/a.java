package com.xunmeng.pinduoduo.event_impl.n;

import android.util.Log;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f14682a = AbTest.instance().isFlowControl("ab_stat_token_6040", true);

    public static Map<String, String> b(String str, String str2, String str3) {
        String stackTraceString;
        HashMap hashMap = new HashMap();
        String c = c.c(NewBaseApplication.c());
        int b = b.b();
        try {
            try {
                com.xunmeng.pinduoduo.secure_interface.d.a().v(str, str2, str3, hashMap, c, b);
            } catch (UnsatisfiedLinkError unused) {
                com.xunmeng.pinduoduo.secure_interface.d.a().v(str, str2, str3, hashMap, c, b);
            } catch (Throwable th) {
                Logger.e("Event.Impl.SignatureUtil", th);
                stackTraceString = Log.getStackTraceString(th);
            }
            stackTraceString = com.pushsdk.a.d;
        } catch (Throwable th2) {
            Logger.e("Event.Impl.SignatureUtil", th2);
            stackTraceString = Log.getStackTraceString(th2);
        }
        if (hashMap.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073jM", "0");
            c(stackTraceString);
        }
        return hashMap;
    }

    private static void c(String str) {
        ITracker.error().c(NewBaseApplication.getContext()).e(30115).f(str).d(2).l();
    }
}

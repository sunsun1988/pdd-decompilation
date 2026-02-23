package com.xunmeng.pinduoduo.market_ad_forward;

import android.app.PddActivityThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    private static String e = "MRF.ForwardPerfTracker";

    public static void b(final String str, final UnifiedJumpTrackData unifiedJumpTrackData) {
        com.xunmeng.pinduoduo.market_ad_common.util.e.b(new Runnable(str, unifiedJumpTrackData) { // from class: com.xunmeng.pinduoduo.market_ad_forward.f

            /* renamed from: a  reason: collision with root package name */
            private final String f18082a;
            private final UnifiedJumpTrackData b;

            @Override // java.lang.Runnable
            public void run() {
                e.c(this.f18082a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18082a = str;
                this.b = unifiedJumpTrackData;
            }
        }, "ForwardPerfTracker#trackPmmUnifiedJumpAsync");
    }

    public static void c(String str, UnifiedJumpTrackData unifiedJumpTrackData) {
        if (unifiedJumpTrackData != null && c.c()) {
            String c = unifiedJumpTrackData.c();
            String b = unifiedJumpTrackData.b();
            if (unifiedJumpTrackData.a() <= 0) {
                unifiedJumpTrackData.d(SystemClock.elapsedRealtime());
            }
            long elapsedRealtime = SystemClock.elapsedRealtime() - unifiedJumpTrackData.a();
            PddActivityThread.getApplication();
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", str);
            if (c == null) {
                c = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "biz_type", c);
            try {
                if (!TextUtils.isEmpty(b) && b.contains("?")) {
                    hashMap.put("page_url_path", b.substring(0, b.indexOf("?")));
                } else {
                    hashMap.put("page_url_path", com.pushsdk.a.d);
                }
            } catch (Exception e2) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_url_path", com.pushsdk.a.d);
                Logger.logI(e, com.xunmeng.pinduoduo.aop_defensor.l.s(e2), "0");
            }
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, str + "_cost", Long.valueOf(elapsedRealtime));
            ITracker.PMMReport().customReport(new c.a().q(70055L).l(hashMap).o(hashMap2).v());
            Logger.logI(e, "\u0005\u00073XS\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, hashMap, hashMap2);
        }
    }

    public static void a(Pair<String, String> pair, String str, String str2, String str3) {
        if (c.c()) {
            PddActivityThread.getApplication();
        }
    }
}

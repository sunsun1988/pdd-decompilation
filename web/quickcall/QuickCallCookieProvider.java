package com.xunmeng.pinduoduo.web.quickcall;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.web.parallelrequesthtml.d;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import okhttp3.HttpUrl;
import okhttp3.m;
import okhttp3.n;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class QuickCallCookieProvider implements n {

    /* renamed from: a  reason: collision with root package name */
    public static AtomicLong f26106a = new AtomicLong(-1);
    public static AtomicLong b = new AtomicLong(-1);
    private static volatile b g = new a();

    @Override // okhttp3.n
    public void c(HttpUrl httpUrl, List<m> list) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000762i\u0005\u0007%s", "0", httpUrl);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        g.b(httpUrl, list);
        f26106a.set(SystemClock.elapsedRealtime() - elapsedRealtime);
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007631", "0");
    }

    @Override // okhttp3.n
    public List<m> d(HttpUrl httpUrl) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000763H\u0005\u0007%s", "0", httpUrl);
        if (httpUrl != null && !TextUtils.equals(com.xunmeng.pinduoduo.web_url_handler.b.a.k(httpUrl.toString()), d.a().h())) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            List<m> a2 = g.a(httpUrl);
            b.set(SystemClock.elapsedRealtime() - elapsedRealtime);
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007652", "0");
            return a2;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000764w", "0");
        return Collections.emptyList();
    }

    @Deprecated
    public static void e(WebResourceRequest webResourceRequest) {
    }
}

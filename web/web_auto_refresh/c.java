package com.xunmeng.pinduoduo.web.web_auto_refresh;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f26125a;

    public static void b(final String str, final boolean z, final String str2, final String str3) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), str2, str3}, null, f26125a, true, 18833).f1422a || str == null) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "WebPageAutoRefreshReporter#reportInterceptRequest", new Runnable(str, z, str3, str2) { // from class: com.xunmeng.pinduoduo.web.web_auto_refresh.d

            /* renamed from: a  reason: collision with root package name */
            private final String f26126a;
            private final boolean b;
            private final String c;
            private final String d;

            @Override // java.lang.Runnable
            public void run() {
                c.g(this.f26126a, this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26126a = str;
                this.b = z;
                this.c = str3;
                this.d = str2;
            }
        });
    }

    public static void c(final String str, final String str2, final int i, final int i2, final String str3, final Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{str, str2, new Integer(i), new Integer(i2), str3, map}, null, f26125a, true, 18838).f1422a || str == null) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "WebPageAutoRefreshReporter#reportInterceptRequest", new Runnable(str, str2, i, i2, str3, map) { // from class: com.xunmeng.pinduoduo.web.web_auto_refresh.e

            /* renamed from: a  reason: collision with root package name */
            private final String f26127a;
            private final String b;
            private final int c;
            private final int d;
            private final String e;
            private final Map f;

            @Override // java.lang.Runnable
            public void run() {
                c.f(this.f26127a, this.b, this.c, this.d, this.e, this.f);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26127a = str;
                this.b = str2;
                this.c = i;
                this.d = i2;
                this.e = str3;
                this.f = map;
            }
        });
    }

    public static void d(final String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, null, f26125a, true, 24004).f1422a || str == null) {
            return;
        }
        final HashMap hashMap = new HashMap(1);
        l.I(hashMap, "page_url", str);
        l.I(hashMap, "is_refreshed_for_timeout", h(z));
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "WebPageAutoRefreshReporter#reportPageFinishedTimeout", new Runnable(str, hashMap) { // from class: com.xunmeng.pinduoduo.web.web_auto_refresh.f

            /* renamed from: a  reason: collision with root package name */
            private final String f26128a;
            private final Map b;

            @Override // java.lang.Runnable
            public void run() {
                ITracker.PMMReport().customReport(new c.a().q(91466L).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(r0)).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(this.f26128a)).n(this.b).v());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26128a = str;
                this.b = hashMap;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(String str, String str2, int i, int i2, String str3, Map map) {
        HashMap hashMap = new HashMap(1);
        l.I(hashMap, "page_url", str);
        HashMap hashMap2 = new HashMap(4);
        l.I(hashMap2, "auto_refresh_status", str2);
        l.I(hashMap2, "failed_size", String.valueOf(i));
        l.I(hashMap2, "total_size", String.valueOf(i2));
        l.I(hashMap2, "mime_type", str3);
        hashMap2.putAll(map);
        ITracker.PMMReport().customReport(new c.a().q(91456L).l(hashMap2).n(hashMap).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str)).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(str)).v());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(String str, boolean z, String str2, String str3) {
        HashMap hashMap = new HashMap(1);
        l.I(hashMap, "page_url", str);
        HashMap hashMap2 = new HashMap(4);
        l.I(hashMap2, "success", h(z));
        l.I(hashMap2, "intercepted_type", str2);
        l.I(hashMap2, "real_host", str3);
        ITracker.PMMReport().customReport(new c.a().q(91455L).l(hashMap2).n(hashMap).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str)).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(str)).v());
    }

    private static String h(boolean z) {
        if (z) {
            return "1";
        }
        return "0";
    }
}

package com.xunmeng.pinduoduo.web.j;

import android.os.SystemClock;
import com.xunmeng.pinduoduo.web.parallelrequesthtml.ParallelRequestHtmlUtil;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public static long f25993a = -1;
    private static com.xunmeng.pinduoduo.aa.b c = new com.xunmeng.pinduoduo.aa.b() { // from class: com.xunmeng.pinduoduo.web.j.p.1
        @Override // com.xunmeng.pinduoduo.aa.b
        public void m_() {
            super.m_();
            p.f25993a = SystemClock.elapsedRealtime();
            ParallelRequestHtmlUtil.quickCallPreconnect();
        }

        @Override // com.xunmeng.pinduoduo.aa.b
        public void n_() {
            com.xunmeng.pinduoduo.web.resourceprefetch.g.b().e();
        }
    };

    public static void b() {
        com.xunmeng.pinduoduo.aa.a.a().f(c);
    }
}

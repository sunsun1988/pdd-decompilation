package com.xunmeng.pinduoduo.msg_floating.biz;

import android.app.PddActivityThread;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import com.xunmeng.pinduoduo.msg_floating.data.TemplateData;
import com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m {
    private static volatile m c;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class a implements CoreViewContext.b {
        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.b
        public void a(View view) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742L", "0");
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.b
        public void b(int i, String str, Exception exc) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743B", "0");
        }

        private a() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private class b implements CoreViewContext.c {
        private final String f;

        b(String str) {
            this.f = str;
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.c
        public void b(String str, boolean z) {
            if (!TextUtils.isEmpty(this.f) && !z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000743u\u0005\u0007%s", "0", this.f);
                com.xunmeng.pinduoduo.msg_floating.data.a.k(this.f, str);
            }
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.c
        public void c() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743v", "0");
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.c
        public void d() {
            if (AbTest.isTrue("ab_mrs_preload_m1_clear_msg_6920", false)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000743I", "0");
                com.xunmeng.pinduoduo.market_ad_common.tracker.a.f(String.valueOf(-1), "ares", true, "le_pre_m1_err");
                com.xunmeng.pinduoduo.msg_floating.data.a.c();
            }
        }

        @Override // com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext.c
        public void e() {
            com.xunmeng.pinduoduo.msg_floating.ui.a.a(this);
        }
    }

    public static synchronized m a() {
        m mVar;
        synchronized (m.class) {
            if (c == null) {
                synchronized (m.class) {
                    if (c == null) {
                        c = new m();
                    }
                }
            }
            mVar = c;
        }
        return mVar;
    }

    public void b(FloatingData floatingData) {
        if (floatingData == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742M", "0");
            return;
        }
        TemplateData templateData = floatingData.getTemplateData();
        if (templateData == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742N", "0");
        } else if (templateData.l()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742O", "0");
        } else {
            String d = templateData.d();
            CoreViewContext coreViewContext = new CoreViewContext();
            coreViewContext.b(templateData.a());
            coreViewContext.d(templateData.m());
            coreViewContext.j(new b(d));
            coreViewContext.e(new a());
            new com.xunmeng.pinduoduo.msg_floating.ui.d(PddActivityThread.getApplication(), coreViewContext, "mk_a_preload").a();
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743A\u0005\u0007%s", "0", d);
        }
    }

    private m() {
    }
}

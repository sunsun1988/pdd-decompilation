package com.xunmeng.pinduoduo.chat.messagebox.external;

import cc.suitalk.ipcinvoker.IPCTask;
import com.aimi.android.common.util.n;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.messagebox.sync.a.e;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a(final String str) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072ZG\u0005\u0007%s", "0", str);
        if (n.d(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo")) {
            IPCTask.h("com.xunmeng.pinduoduo").k(c.class).e(str).d(false).c(false, new cc.suitalk.ipcinvoker.c(str) { // from class: com.xunmeng.pinduoduo.chat.messagebox.external.b

                /* renamed from: a  reason: collision with root package name */
                private final String f11958a;

                @Override // cc.suitalk.ipcinvoker.c
                public void i(Object obj) {
                    a.b(this.f11958a, (Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11958a = str;
                }
            }).f();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072ZM", "0");
            return;
        }
        e.c(str);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730c", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(String str, Boolean bool) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730d\u0005\u0007%s", "0", bool);
        if (bool == null || !p.g(bool)) {
            e.c(str);
        }
    }
}

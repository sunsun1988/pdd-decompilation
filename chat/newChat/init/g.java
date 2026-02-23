package com.xunmeng.pinduoduo.chat.newChat.init;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.newChat.base.a.h;
import com.xunmeng.pinduoduo.chat.newChat.base.a.i;
import com.xunmeng.pinduoduo.chat.newChat.base.a.k;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    public static void b() {
        PLog.logE(com.pushsdk.a.d, "\u0005\u000732j", "0");
        a.c();
        k.c();
        i.b();
        h.b();
        com.xunmeng.pinduoduo.chat.newChat.base.a.a.c();
    }

    public static void a() {
        if (!com.aimi.android.common.auth.b.K()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007329", "0");
            return;
        }
        for (com.xunmeng.pinduoduo.chat.unifylayer.config.a aVar : com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().b().values()) {
            a.a(aVar.i());
            if (aVar.b()) {
                k.a(aVar.i());
            }
            if (aVar.a()) {
                i.a(aVar.i());
            }
            h.a(aVar.i());
            com.xunmeng.pinduoduo.chat.newChat.base.a.a.a(aVar.i());
        }
    }

    public static void c() {
        if (!com.aimi.android.common.auth.b.K()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007329", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000732G", "0");
        for (com.xunmeng.pinduoduo.chat.unifylayer.config.a aVar : com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().b().values()) {
            if (a.b(aVar.i())) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(aVar.i()).g();
            }
        }
    }

    public static void d() {
        if (!com.aimi.android.common.auth.b.K()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007329", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000733b", "0");
        for (com.xunmeng.pinduoduo.chat.unifylayer.config.a aVar : com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().b().values()) {
            if (a.b(aVar.i())) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(aVar.i()).h();
            }
        }
    }
}

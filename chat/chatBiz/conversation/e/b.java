package com.xunmeng.pinduoduo.chat.chatBiz.conversation.e;

import android.os.SystemClock;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.d;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10327a;
    private static boolean p;
    private static boolean q = AbTest.isTrue("ab_chat_enable_conv_stat_6900", true);
    private static com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.d r;

    public static void c() {
        if (!com.android.efix.d.c(new Object[0], null, f10327a, true, 21509).f1422a && q && com.aimi.android.common.auth.b.K()) {
            com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.d dVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.d();
            r = dVar;
            dVar.b = s();
        }
    }

    public static void d() {
        if (com.android.efix.d.c(new Object[0], null, f10327a, true, 21514).f1422a || !b()) {
            return;
        }
        r.c = s();
    }

    public static void e(String str) {
        if (com.android.efix.d.c(new Object[]{str}, null, f10327a, true, 21515).f1422a || !b()) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(r.e, str, new d.a(str));
        r.f.incrementAndGet();
    }

    public static void f(String str) {
        d.a aVar;
        if (!com.android.efix.d.c(new Object[]{str}, null, f10327a, true, 21522).f1422a && b() && (aVar = (d.a) com.xunmeng.pinduoduo.aop_defensor.l.h(r.e, str)) != null && aVar.c == 0) {
            aVar.c = s();
        }
    }

    public static void g(String str, int i) {
        d.a aVar;
        if (!com.android.efix.d.c(new Object[]{str, new Integer(i)}, null, f10327a, true, 21524).f1422a && b() && (aVar = (d.a) com.xunmeng.pinduoduo.aop_defensor.l.h(r.e, str)) != null && aVar.d == 0) {
            aVar.d = s();
            aVar.h = i;
            if (i == 0) {
                k(aVar);
            }
        }
    }

    public static void h(String str) {
        d.a aVar;
        if (!com.android.efix.d.c(new Object[]{str}, null, f10327a, true, 21526).f1422a && b() && (aVar = (d.a) com.xunmeng.pinduoduo.aop_defensor.l.h(r.e, str)) != null && aVar.e == 0) {
            aVar.e = s();
        }
    }

    public static void i(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, null, f10327a, true, 21530).f1422a || !b()) {
            return;
        }
        m.b.i(list).n(c.f10328a).m(d.f10329a);
    }

    public static void j(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, null, f10327a, true, 21536).f1422a || !b()) {
            return;
        }
        m.b.i(list).n(e.f10330a).m(f.f10331a);
    }

    public static void k(d.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, null, f10327a, true, 21537).f1422a) {
            return;
        }
        long s = s();
        PLog.logI("ConvStatHelper", "sceneType=" + com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(aVar.b) + " finish cost " + aVar.i(r.c), "0");
        if (r.f.decrementAndGet() == 0) {
            p = true;
            r.d = s;
            PLog.logI("ConvStatHelper", "all finish cost " + r.g(), "0");
            if (com.xunmeng.pinduoduo.chat.api.debug.a.a()) {
                ToastUtil.showCustomToast(com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.getDefault(), "耗时%.1f秒", Float.valueOf(((float) (s - r.c)) / 1000.0f)));
            }
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ConvStatHelper#convStat", g.f10332a);
        }
    }

    public static void l(com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.d dVar) {
        d.a aVar = null;
        if (com.android.efix.d.c(new Object[]{dVar}, null, f10327a, true, 21540).f1422a || dVar == null) {
            return;
        }
        String uuid = UUID.randomUUID().toString();
        for (String str : dVar.e.keySet()) {
            d.a aVar2 = (d.a) com.xunmeng.pinduoduo.aop_defensor.l.h(dVar.e, str);
            if (aVar2 != null && (aVar == null || aVar.g < aVar2.g)) {
                aVar = aVar2;
            }
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "reportId", uuid);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "statVersion", "4");
        hashMap2.putAll(dVar.g());
        if (aVar != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sceneType", String.valueOf(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(aVar.b)));
            hashMap2.putAll(aVar.i(dVar.c));
        }
        ITracker.PMMReport().customReport(new c.a().q(91508L).l(hashMap).o(hashMap2).n(new HashMap()).v());
    }

    private static long s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f10327a, true, 21542);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return SystemClock.uptimeMillis();
    }

    public static boolean b() {
        if (q && r != null && !p) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(String str) {
        d.a aVar = (d.a) com.xunmeng.pinduoduo.aop_defensor.l.h(r.e, str);
        if (aVar != null && aVar.g == 0 && aVar.d > 0) {
            aVar.g = s();
            k(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void o(String str) {
        d.a aVar = (d.a) com.xunmeng.pinduoduo.aop_defensor.l.h(r.e, str);
        if (aVar != null && aVar.f == 0) {
            aVar.f = s();
        }
    }
}

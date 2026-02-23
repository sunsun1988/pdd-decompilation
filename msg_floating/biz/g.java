package com.xunmeng.pinduoduo.msg_floating.biz;

import android.app.PddActivityThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.msg_base_resource.util.ReadyImprCode;
import com.xunmeng.pinduoduo.msg_floating.data.DisplayControlData;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import com.xunmeng.pinduoduo.msg_floating.data.TemplateData;
import com.xunmeng.pinduoduo.msg_floating.ui.MsgViewService;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    private static volatile g n;
    private static volatile boolean p;
    private volatile boolean o = false;
    private volatile boolean q;
    private volatile long r;
    private volatile boolean s;
    private final boolean t;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {

        /* renamed from: a  reason: collision with root package name */
        public static final int f18193a = ReadyImprCode.RESOURCE_FREQUCENCY_LIMIT.getCode();
        public static final int b = ReadyImprCode.NO_OVERLAY_PERMISSION.getCode();
        public static final int c = ReadyImprCode.OVERLAY_EXCEPTION_DOWNGRADE.getCode();
    }

    public void c(boolean z, boolean z2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000743t\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Boolean.valueOf(z2));
        this.q = z;
    }

    private static void D(FloatingData floatingData) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007470", "0");
        floatingData.setImprType(com.xunmeng.pinduoduo.msg_floating.a.a.d());
        j.h(floatingData);
        MsgViewService.a(PddActivityThread.getApplication(), floatingData);
    }

    public static synchronized g a() {
        g gVar;
        synchronized (g.class) {
            if (n == null) {
                synchronized (g.class) {
                    if (n == null) {
                        n = new g();
                    }
                }
            }
            gVar = n;
        }
        return gVar;
    }

    public static void j(com.xunmeng.pinduoduo.market_ad_common.scheduler.a<Integer> aVar, boolean z, String str) {
        int i;
        if (aVar != null) {
            if (z) {
                i = 100;
            } else {
                i = 102;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u0007483\u0005\u0007%d", "0", Integer.valueOf(i));
            aVar.a(Integer.valueOf(i), str);
            a().k(z);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u0007484", "0");
    }

    private ReadyImprCode u(String str, FloatingData floatingData) {
        if (floatingData == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000744a", "0");
            return ReadyImprCode.EMPTY_DATA;
        } else if (!floatingData.localValid()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000744b", "0");
            return ReadyImprCode.INVALID_DATA;
        } else if (!floatingData.isValid()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000744c", "0");
            return ReadyImprCode.INVALID_DATA;
        } else {
            DisplayControlData popupInfo = floatingData.getPopupInfo();
            if (popupInfo == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744d", "0");
                return ReadyImprCode.EMPTY_DATA;
            } else if (w(popupInfo.needShowOnLocalDau())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744e", "0");
                return ReadyImprCode.LOCAL_DAU;
            } else if (popupInfo.isCheckNoticePermission() && !com.xunmeng.pinduoduo.market_ad_common.util.d.a()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744f", "0");
                return ReadyImprCode.NO_NOTICE_PERMISSION;
            } else if (x(str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744g", "0");
                return ReadyImprCode.PDD_FOREGROUND;
            } else if (!com.aimi.android.common.build.a.f883a && !com.xunmeng.pinduoduo.market_ad_common.c.a.f(floatingData.getResourceType())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744h", "0");
                return ReadyImprCode.QUOTA_LIMIT;
            } else if (!f.a(str, floatingData)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744i", "0");
                return ReadyImprCode.SHOW_CONFIG;
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744j", "0");
                return ReadyImprCode.READY;
            }
        }
    }

    private void v(FloatingData floatingData, int i) {
        if (i > 0 && c.D()) {
            int imprOccasion = floatingData.getImprOccasion();
            Map<String, String> l = com.xunmeng.pinduoduo.msg_floating.a.a.l(floatingData);
            com.xunmeng.pinduoduo.aop_defensor.l.I(l, "enqueue_result", String.valueOf(i));
            com.xunmeng.pinduoduo.msg_base_resource.util.h.c(imprOccasion, ReadyImprCode.RESOURCE_ENQUEUE, "check resource enqueue", l, com.xunmeng.pinduoduo.msg_floating.a.a.n(imprOccasion, floatingData));
        }
    }

    private boolean w(boolean z) {
        if (z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000744A", "0");
            return false;
        }
        return com.xunmeng.pinduoduo.msg_base_resource.util.a.e();
    }

    private boolean x(String str) {
        Logger.logI("LFS.MsgFloatingManager", "check app is front: " + str, "0");
        if (TextUtils.equals(str, com.xunmeng.pinduoduo.msg_floating.a.h.b)) {
            return false;
        }
        return com.xunmeng.pinduoduo.msg_base_resource.util.a.f();
    }

    public void b() {
        if (!p) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007431", "0");
        } else if (this.o) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007432", "0");
        } else {
            e.a().b();
            this.q = ScreenUtil.isScreenOn();
            boolean e = com.xunmeng.pinduoduo.bridge.a.e();
            Logger.logI("LFS.MsgFloatingManager", "HtjBridge status " + e, "0");
            if (e) {
                com.xunmeng.basiccomponent.titan.i.o(10087, new MsgDebugPushHandler());
            }
            this.o = true;
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743s", "0");
        }
    }

    public ReadyImprCode d(String str, FloatingData floatingData) {
        Logger.logI("LFS.MsgFloatingManager", "tryShowFloatingView: " + str, "0");
        if (TextUtils.equals(com.xunmeng.pinduoduo.msg_floating.a.h.d, str) && c.b()) {
            if (!ScreenUtil.isScreenOn()) {
                Logger.logI("LFS.MsgFloatingManager", "not show when screen off, imprScene=" + str, "0");
                return ReadyImprCode.SCREEN_OFF;
            } else if (ScreenUtil.isScreenLocked()) {
                Logger.logI("LFS.MsgFloatingManager", "not show when screen lock, imprScene=" + str, "0");
                return ReadyImprCode.SCREEN_LOCK;
            }
        } else if (!this.q) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743J", "0");
            return ReadyImprCode.SCREEN_OFF;
        }
        if (y(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000743K", "0");
            A();
            return ReadyImprCode.LANDSCAPE;
        }
        return u(str, floatingData);
    }

    public void h(FloatingData floatingData, TemplateData templateData, int i, String str, Exception exc) {
        Logger.logE("LFS.MsgFloatingManager", "onFloatingViewRenderFailed: data=" + floatingData, "0");
        Logger.e("LFS.MsgFloatingManager", "onFloatingViewRenderFailed, errorCode=" + i + ", " + str, exc);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lego_error_code", String.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lego_error_message", str);
        hashMap.putAll(com.xunmeng.pinduoduo.msg_floating.a.a.l(floatingData));
        if (templateData != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "template_url", String.valueOf(templateData.d()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "template_content", String.valueOf(templateData.e()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "template_data", String.valueOf(templateData.f()));
        }
        com.xunmeng.pinduoduo.msg_base_resource.util.h.i(floatingData.getResourceType(), floatingData.getImprOccasion(), hashMap);
    }

    public void k(boolean z) {
        Logger.logI("LFS.MsgFloatingManager", "set showing: " + z, "0");
        this.s = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(FloatingData floatingData, DisplayControlData displayControlData, com.xunmeng.pinduoduo.market_ad_common.scheduler.a aVar) {
        boolean z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000748j", "0");
        int C = C(floatingData, displayControlData);
        if (C == 0) {
            z = true;
        } else {
            z = false;
        }
        j(aVar, z, String.valueOf(C));
    }

    private g() {
        boolean z = false;
        this.r = 0L;
        p = com.xunmeng.pinduoduo.market_ad_common.util.b.c("ab_lfs_enable_msg_show_6620", "false");
        z = (com.xunmeng.pinduoduo.market_ad_common.util.b.d("ab_lfs_enable_last_show_time_storage_6720", false) || com.aimi.android.common.build.a.f883a) ? true : true;
        this.t = z;
        if (z) {
            this.r = com.xunmeng.pinduoduo.msg_floating.data.a.y();
        }
    }

    private void A() {
        if (c.i() && !c.j()) {
            com.xunmeng.pinduoduo.msg_base_resource.util.g.d("LFS#checkLandscapeDisagreement", i.f18195a);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007465", "0");
        }
    }

    private boolean B() {
        if (!AbTest.instance().isFlowControl("ab_floating_disable_frequency_limit_5290", false) && (!com.xunmeng.pinduoduo.bridge.a.e() || !p.g(com.xunmeng.pinduoduo.bridge.a.x("notification.skip_ares_cold_time_limit")))) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long b = com.xunmeng.pinduoduo.msg_floating.a.a.b();
            Logger.logI(com.pushsdk.a.d, "\u0005\u000746p\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(elapsedRealtime), Long.valueOf(this.r), Long.valueOf(b));
            if (this.r <= 0 || elapsedRealtime - this.r >= b) {
                return false;
            }
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007466", "0");
        return false;
    }

    private int C(FloatingData floatingData, DisplayControlData displayControlData) {
        if (B()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000746q", "0");
            int imprOccasion = floatingData.getImprOccasion();
            com.xunmeng.pinduoduo.msg_base_resource.util.h.c(imprOccasion, ReadyImprCode.RESOURCE_FREQUCENCY_LIMIT, "check resource frequency limit", com.xunmeng.pinduoduo.msg_floating.a.a.l(floatingData), com.xunmeng.pinduoduo.msg_floating.a.a.n(imprOccasion, floatingData));
            return a.f18193a;
        }
        floatingData.setImplId(com.xunmeng.pinduoduo.msg_floating.a.h.f());
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746J", "0");
        int c = e.a().c(floatingData, displayControlData);
        if (c == 0) {
            D(floatingData);
            return 0;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746K", "0");
        int imprOccasion2 = floatingData.getImprOccasion();
        com.xunmeng.pinduoduo.msg_base_resource.util.h.c(imprOccasion2, ReadyImprCode.METHOD_NOT_SUPPORT, "check method not support", com.xunmeng.pinduoduo.msg_floating.a.a.l(floatingData), com.xunmeng.pinduoduo.msg_floating.a.a.n(imprOccasion2, floatingData));
        return c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l() {
        try {
            com.xunmeng.pinduoduo.msg_floating.a.f.a(PddActivityThread.getApplication()).d();
        } catch (Exception e) {
            Logger.logE("LFS.MsgFloatingManager", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }

    private boolean y(String str) {
        if (c.e()) {
            if (TextUtils.equals(str, com.xunmeng.pinduoduo.msg_floating.a.h.b)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744R", "0");
                return false;
            }
            int o = com.xunmeng.pinduoduo.msg_floating.data.a.o();
            if (o >= 2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000745j\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(o), 2);
                return false;
            }
            boolean p2 = com.xunmeng.pinduoduo.msg_floating.a.a.p();
            if (p2) {
                com.xunmeng.pinduoduo.msg_floating.data.a.p();
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745k\u0005\u0007%s", "0", Boolean.valueOf(p2));
            return p2;
        }
        return z();
    }

    private boolean z() {
        if (AbTest.instance().isFlowControl("ab_floating_disable_orientation_check_5270", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745H", "0");
            return false;
        } else if (c.j()) {
            return com.xunmeng.pinduoduo.msg_floating.a.f.a(PddActivityThread.getApplication()).b();
        } else {
            return com.xunmeng.pinduoduo.msg_floating.a.a.p();
        }
    }

    public ReadyImprCode e(FloatingData floatingData) {
        if (!c.c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007444", "0");
            return ReadyImprCode.AB_NOT_HIT;
        } else if (!ScreenUtil.isScreenOn()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007445", "0");
            return ReadyImprCode.SCREEN_OFF;
        } else if (ScreenUtil.isScreenLocked()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007446", "0");
            return ReadyImprCode.SCREEN_LOCK;
        } else if (z()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007447", "0");
            A();
            return ReadyImprCode.LANDSCAPE;
        } else if (AppUtils.A()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007448", "0");
            return ReadyImprCode.AUDIO_PLAY;
        } else if (AppUtils.B()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007449", "0");
            return ReadyImprCode.TELEPHONE_CALL;
        } else {
            return u(com.xunmeng.pinduoduo.msg_floating.a.h.f18185a, floatingData);
        }
    }

    public void f(final FloatingData floatingData, final DisplayControlData displayControlData, final com.xunmeng.pinduoduo.market_ad_common.scheduler.a<Integer> aVar, String str) {
        floatingData.getPerformanceData().setTriggerShowTime(System.currentTimeMillis());
        floatingData.setImprScene(str);
        com.xunmeng.pinduoduo.msg_floating.a.a.k(floatingData);
        Logger.logI("LFS.MsgFloatingManager", "performShowMessage:  " + str, "0");
        int e = com.xunmeng.pinduoduo.ae.a.d().e(new Runnable(this, floatingData, displayControlData, aVar) { // from class: com.xunmeng.pinduoduo.msg_floating.biz.h

            /* renamed from: a  reason: collision with root package name */
            private final g f18194a;
            private final FloatingData b;
            private final DisplayControlData c;
            private final com.xunmeng.pinduoduo.market_ad_common.scheduler.a d;

            @Override // java.lang.Runnable
            public void run() {
                this.f18194a.m(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18194a = this;
                this.b = floatingData;
                this.c = displayControlData;
                this.d = aVar;
            }
        });
        Logger.logI("LFS.MsgFloatingManager", "Runnable queue result: " + e, "0");
        v(floatingData, e);
    }

    public void g(FloatingData floatingData) {
        com.xunmeng.pinduoduo.msg_floating.data.a.c();
        this.r = SystemClock.elapsedRealtime();
        if (this.t) {
            com.xunmeng.pinduoduo.msg_floating.data.a.x(this.r);
        }
        DisplayControlData popupInfo = floatingData.getPopupInfo();
        if (popupInfo != null) {
            com.xunmeng.pinduoduo.msg_floating.data.a.e(floatingData.getResourceType(), popupInfo.getAckId(), popupInfo.getAckInfo(), floatingData.getServerTime());
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747v", "0");
        }
        j.b(floatingData);
        com.xunmeng.pinduoduo.msg_floating.data.a.z();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747I\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", floatingData.getImprType(), floatingData.getImprScene(), floatingData.getBizType(), floatingData.getAckId());
    }

    public void i(FloatingData floatingData, DisplayControlData displayControlData) {
        if (e.a().c(floatingData, displayControlData) == 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007481", "0");
            MsgViewService.a(PddActivityThread.getApplication(), floatingData);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007482", "0");
    }
}

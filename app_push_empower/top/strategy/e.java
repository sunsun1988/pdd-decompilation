package com.xunmeng.pinduoduo.app_push_empower.top.strategy;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.app.NotificationCompat;
import android.support.v4.media.session.MediaSessionCompat;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e implements c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Integer, com.xunmeng.pinduoduo.app_push_empower.top.d> f7730a = new ConcurrentHashMap();

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void d(int i, NotificationHelper.Builder builder) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072gK\u0005\u0007%d", "0", Integer.valueOf(i));
        com.xunmeng.pinduoduo.app_push_empower.top.d dVar = (com.xunmeng.pinduoduo.app_push_empower.top.d) l.h(this.f7730a, Integer.valueOf(i));
        if (dVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072gP\u0005\u0007%d", "0", Integer.valueOf(i));
        } else if (!dVar.d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072gQ\u0005\u0007%d", "0", Integer.valueOf(i));
            MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(NewBaseApplication.getContext(), String.valueOf(i));
            builder.setStyle(new NotificationCompat.MediaStyle().setMediaSession(mediaSessionCompat.f()));
            mediaSessionCompat.e();
        } else {
            builder.setStyle(null);
            this.f7730a.remove(Integer.valueOf(i));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072hf\u0005\u0007%d", "0", Integer.valueOf(i));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void f(int i) {
        com.xunmeng.pinduoduo.app_push_empower.top.d dVar = (com.xunmeng.pinduoduo.app_push_empower.top.d) l.h(this.f7730a, Integer.valueOf(i));
        if (dVar == null) {
            return;
        }
        dVar.h();
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void g(int i) {
        this.f7730a.remove(Integer.valueOf(i));
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void h(int i, boolean z) {
        Logger.logI("Pdd.OnTop.MediaStyleStrategy", "[cancelOnTop] id:" + i, "0");
        com.xunmeng.pinduoduo.app_push_empower.top.d dVar = (com.xunmeng.pinduoduo.app_push_empower.top.d) l.h(this.f7730a, Integer.valueOf(i));
        if (dVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072hn", "0");
            return;
        }
        dVar.e();
        if (z) {
            dVar.k().b();
        }
        dVar.k().c();
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public boolean i(int i) {
        com.xunmeng.pinduoduo.app_push_empower.top.d dVar = (com.xunmeng.pinduoduo.app_push_empower.top.d) l.h(this.f7730a, Integer.valueOf(i));
        if (dVar == null) {
            return false;
        }
        if (!com.xunmeng.pinduoduo.app_push_empower.b.a.r()) {
            Logger.logI("Pdd.OnTop.MediaStyleStrategy", "[canOnTopNow] ab false, id:" + i, "0");
            return false;
        } else if (AbTest.instance().isFlowControl("ab_push_refresh_check_showing_5540", true) && !com.xunmeng.pinduoduo.app_push_base.utils.c.b(i)) {
            Logger.logI("Pdd.OnTop.MediaStyleStrategy", "[canOnTopNow] not showing, id:" + i, "0");
            return false;
        } else if (dVar.b() <= System.currentTimeMillis() || dVar.d() || !com.xunmeng.pinduoduo.app_push_base.b.c.b().d(dVar.a(), dVar.i(), dVar.c(), dVar.f())) {
            return false;
        } else {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public boolean c(com.xunmeng.pinduoduo.app_push_empower.top.d dVar) {
        if (!com.xunmeng.pinduoduo.app_push_empower.b.a.r()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072ft", "0");
            return false;
        } else if (dVar.j()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072fu", "0");
            return false;
        } else {
            int i = Build.VERSION.SDK_INT;
            if (RomOsUtil.d()) {
                if (i <= 29 && i >= 26) {
                    l.I(this.f7730a, Integer.valueOf(dVar.a()), dVar);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072fy\u0005\u0007%d", "0", Integer.valueOf(i));
                    return true;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072fz\u0005\u0007%d", "0", Integer.valueOf(i));
                return false;
            } else if (RomOsUtil.b()) {
                if (com.xunmeng.pinduoduo.app_push_base.e.a(11) && com.xunmeng.pinduoduo.app_push_empower.b.a.s()) {
                    l.I(this.f7730a, Integer.valueOf(dVar.a()), dVar);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072g9", "0");
                    return true;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072ga", "0");
                return false;
            } else if (RomOsUtil.c()) {
                if ((i == 27 || i == 26) && com.xunmeng.pinduoduo.app_push_empower.b.a.s()) {
                    l.I(this.f7730a, Integer.valueOf(dVar.a()), dVar);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072ge\u0005\u0007%d", "0", Integer.valueOf(i));
                    return true;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072gf\u0005\u0007%d", "0", Integer.valueOf(i));
                return false;
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072gJ", "0");
                return false;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void e(int i, Notification notification) {
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public EOnTopStrategy j() {
        return EOnTopStrategy.MEDIA_STYLE;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void m() {
        d.a(this);
    }
}

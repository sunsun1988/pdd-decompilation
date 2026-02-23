package com.xunmeng.pinduoduo.app_push_empower.top.strategy;

import android.app.Notification;
import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Integer, com.xunmeng.pinduoduo.app_push_empower.top.d> f7729a = new ConcurrentHashMap();

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void e(int i, Notification notification) {
        long c;
        com.xunmeng.pinduoduo.app_push_empower.top.d dVar = (com.xunmeng.pinduoduo.app_push_empower.top.d) l.h(this.f7729a, Integer.valueOf(i));
        if (dVar == null) {
            return;
        }
        if (dVar.c() == 0) {
            c = System.currentTimeMillis();
        } else {
            c = dVar.c();
        }
        if (dVar.d()) {
            notification.when = c;
            this.f7729a.remove(Integer.valueOf(i));
            return;
        }
        notification.when = dVar.b();
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void f(int i) {
        com.xunmeng.pinduoduo.app_push_empower.top.d dVar = (com.xunmeng.pinduoduo.app_push_empower.top.d) l.h(this.f7729a, Integer.valueOf(i));
        if (dVar == null) {
            return;
        }
        dVar.h();
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void g(int i) {
        this.f7729a.remove(Integer.valueOf(i));
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void h(int i, boolean z) {
        Logger.logI("Pdd.OnTop.FeatureTimeStrategy", "[cancelOnTop] id:" + i, "0");
        com.xunmeng.pinduoduo.app_push_empower.top.d dVar = (com.xunmeng.pinduoduo.app_push_empower.top.d) l.h(this.f7729a, Integer.valueOf(i));
        if (dVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072fx", "0");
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
        com.xunmeng.pinduoduo.app_push_empower.top.d dVar = (com.xunmeng.pinduoduo.app_push_empower.top.d) l.h(this.f7729a, Integer.valueOf(i));
        if (dVar == null) {
            return false;
        }
        if (!com.xunmeng.pinduoduo.app_push_empower.b.a.k()) {
            Logger.logI("Pdd.OnTop.FeatureTimeStrategy", "[canOnTopNow] ab false, id:" + i, "0");
            return false;
        } else if (!com.xunmeng.pinduoduo.app_push_base.utils.c.b(i)) {
            Logger.logI("Pdd.OnTop.FeatureTimeStrategy", "[canOnTopNow] not showing, id:" + i, "0");
            return false;
        } else if (dVar.b() <= System.currentTimeMillis() || dVar.d() || !com.xunmeng.pinduoduo.app_push_base.b.c.b().d(dVar.a(), dVar.i(), dVar.c(), dVar.f())) {
            return false;
        } else {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public boolean c(com.xunmeng.pinduoduo.app_push_empower.top.d dVar) {
        if (!com.xunmeng.pinduoduo.app_push_empower.b.a.k()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072eV", "0");
            return false;
        }
        if (!dVar.j()) {
            if (com.xunmeng.pinduoduo.app_push_empower.b.a.l() && RomOsUtil.a() && (Build.VERSION.SDK_INT == 23 || Build.VERSION.SDK_INT == 29)) {
                l.I(this.f7729a, Integer.valueOf(dVar.a()), dVar);
                return true;
            } else if (com.xunmeng.pinduoduo.app_push_empower.b.a.m() && RomOsUtil.d() && (Build.VERSION.SDK_INT == 24 || Build.VERSION.SDK_INT == 25)) {
                l.I(this.f7729a, Integer.valueOf(dVar.a()), dVar);
                return true;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072fv", "0");
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void d(int i, NotificationHelper.Builder builder) {
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public EOnTopStrategy j() {
        return EOnTopStrategy.FUTURE_TIME;
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.top.strategy.c
    public void m() {
        d.a(this);
    }
}

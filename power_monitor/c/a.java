package com.xunmeng.pinduoduo.power_monitor.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.power_monitor.data.PowerRecord;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a implements d {
    com.xunmeng.pinduoduo.power.base.a b;

    /* renamed from: a  reason: collision with root package name */
    protected String f19531a = j();
    protected final Map<String, Long> c = new ConcurrentHashMap();
    protected final Map<String, Long> d = new ConcurrentHashMap();

    protected abstract String j();

    @Override // com.xunmeng.pinduoduo.power_monitor.c.d
    public void e(Map<String, String> map) {
        Logger.logI(this.f19531a, "\u0005\u00074z6", "0");
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.d
    public void f(Map<String, String> map) {
        Logger.logI(this.f19531a, "\u0005\u00074z7", "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public double i(double d, long j) {
        if (d <= 0.0d || j <= 0) {
            return 0.0d;
        }
        double d2 = j;
        Double.isNaN(d2);
        return ((d * d2) / 1000.0d) / 3600.0d;
    }

    public a(com.xunmeng.pinduoduo.power.base.a aVar) {
        this.b = aVar;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.d
    public double m(com.xunmeng.pinduoduo.power_monitor.data.h hVar, com.xunmeng.pinduoduo.power_monitor.data.h hVar2, PowerRecord powerRecord) {
        return e.c(this, hVar, hVar2, powerRecord);
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.d
    public void k(String str) {
        e.a(this, str);
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.d
    public void l(String str) {
        e.b(this, str);
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.d
    public boolean g() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.c.d
    public boolean h() {
        return true;
    }
}

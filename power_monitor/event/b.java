package com.xunmeng.pinduoduo.power_monitor.event;

import android.os.PowerManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private boolean f = false;
    private int g = 0;
    private long h;
    private long i;
    private long j;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final b f19561a = new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(int i) {
        Logger.logI("ThermalStatusManager", "onThermalStatusChanged " + i, "0");
        if (i >= this.g) {
            if (i >= 5) {
                this.h++;
            }
            if (i >= 4) {
                this.i++;
            }
            if (i >= 3) {
                this.j++;
            }
        }
        this.g = i;
    }

    public void a() {
        boolean g = com.xunmeng.pinduoduo.power_monitor.utils.c.g();
        Logger.logI("ThermalStatusManager", "enableSysThermalReportAb == " + g, "0");
        if (!g) {
            return;
        }
        Logger.logI("ThermalStatusManager", "hasRegister == " + this.f, "0");
        if (this.f) {
            return;
        }
        ((PowerManager) l.P(NewBaseApplication.getContext(), "power")).addThermalStatusListener(new PowerManager.OnThermalStatusChangedListener(this) { // from class: com.xunmeng.pinduoduo.power_monitor.event.c

            /* renamed from: a  reason: collision with root package name */
            private final b f19562a;

            @Override // android.os.PowerManager.OnThermalStatusChangedListener
            public void onThermalStatusChanged(int i) {
                this.f19562a.e(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19562a = this;
            }
        });
        this.f = true;
    }

    public long b() {
        return this.i;
    }

    public long c() {
        return this.h;
    }

    public long d() {
        return this.j;
    }
}

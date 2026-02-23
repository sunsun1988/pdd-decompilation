package com.xunmeng.pinduoduo.arch.config.scandebugger;

import android.app.PddActivityThread;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class g implements e {
    private final com.xunmeng.pinduoduo.arch.config.debugger.a h;
    private final String i;
    private boolean j;

    protected abstract void f();

    protected abstract void g();

    @Override // com.xunmeng.pinduoduo.arch.config.scandebugger.e
    public void a() {
        if (this.h == null) {
            Logger.logI("ScanDebugger.AbstractDebugger", "init " + this.i + " Debugger is null", "0");
        } else if (this.j) {
            Logger.logI("ScanDebugger.AbstractDebugger", this.i + " Debugger switch is On", "0");
            this.h.d(this.j);
            c();
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.config.scandebugger.e
    public void b(boolean z) {
        if (z == this.j) {
            return;
        }
        Logger.logI("ScanDebugger.AbstractDebugger", this.i + " Debugger switch to: " + z, "0");
        this.j = z;
        this.h.d(z);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.scandebugger.e
    public void d(a aVar) {
        if (this.h == null) {
            Logger.logI("ScanDebugger.AbstractDebugger", "onClearCommand " + this.i + " Debugger is null", "0");
            return;
        }
        if (TextUtils.isEmpty(aVar.b)) {
            this.h.g(null);
            Logger.logI("ScanDebugger.AbstractDebugger", "clear all debugger" + this.i, "0");
        } else {
            this.h.g(aVar.b);
            Logger.logI("ScanDebugger.AbstractDebugger", "clear debugger " + this.i + ": " + aVar.b, "0");
        }
        c();
        d.d(this.i + ImString.getStringForAop(PddActivityThread.getApplication(), R.string.scan_debug_deleted));
    }

    @Override // com.xunmeng.pinduoduo.arch.config.scandebugger.e
    public void e(b bVar) {
        String str;
        String str2;
        if (this.h == null) {
            Logger.logI("ScanDebugger.AbstractDebugger", "onScanResult " + this.i + " Debugger is null", "0");
            return;
        }
        if (l.R("ab", this.i)) {
            str = bVar.d;
            str2 = bVar.f8273a;
        } else {
            str = bVar.f8273a;
            str2 = bVar.d;
        }
        Logger.logI("ScanDebugger.AbstractDebugger", "module is " + this.i + ", scanContent is " + str + ", setValue is " + str2, "0");
        this.h.f(str2, str, new com.xunmeng.pinduoduo.arch.config.debugger.b() { // from class: com.xunmeng.pinduoduo.arch.config.scandebugger.g.1
            @Override // com.xunmeng.pinduoduo.arch.config.debugger.b
            public void a() {
                g.this.g();
            }
        });
    }

    public g(com.xunmeng.pinduoduo.arch.config.debugger.a aVar, boolean z, String str) {
        this.h = aVar;
        this.j = z;
        this.i = str;
    }

    @Override // com.xunmeng.pinduoduo.arch.config.scandebugger.e
    public void c() {
        if (!com.xunmeng.pinduoduo.arch.config.e.a.v()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072pQ", "0");
        } else if (this.h == null) {
            Logger.logI("ScanDebugger.AbstractDebugger", this.i + " debugger is null", "0");
        } else {
            f();
        }
    }
}

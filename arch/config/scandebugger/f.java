package com.xunmeng.pinduoduo.arch.config.scandebugger;

import android.app.PddActivityThread;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f extends g {
    private final com.xunmeng.pinduoduo.mmkv.a h;
    private final com.xunmeng.pinduoduo.arch.config.debugger.a i;

    @Override // com.xunmeng.pinduoduo.arch.config.scandebugger.g
    public void f() {
        d.f8275a.c(this.h.getLong("lastUpdateTime", 0L), this.i.k());
    }

    @Override // com.xunmeng.pinduoduo.arch.config.scandebugger.g
    public void g() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072pS", "0");
        d.d(ImString.getStringForAop(PddActivityThread.getApplication(), R.string.scan_debug_ab_scan_successfully));
        this.h.putLong("lastUpdateTime", System.currentTimeMillis());
        c();
    }

    public f(com.xunmeng.pinduoduo.arch.config.debugger.a aVar, boolean z, String str) {
        super(aVar, z, str);
        this.h = MMKVCompat.m(MMKVModuleSource.BS, "ab-debugger", true);
        this.i = aVar;
    }
}

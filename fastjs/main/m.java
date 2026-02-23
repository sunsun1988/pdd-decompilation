package com.xunmeng.pinduoduo.fastjs.main;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.provider.FileSeparateProvider;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class m {
    private com.xunmeng.pinduoduo.fastjs.c.b f;
    private static final boolean e = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_forbid_non_meco_download_6160", "false"));

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f14929a = com.xunmeng.pinduoduo.arch.config.m.j().x("ab_fetch_component_6330", true);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static m f14930a = new m();
    }

    private void g() {
        com.xunmeng.pinduoduo.fastjs.c.a aVar = new com.xunmeng.pinduoduo.fastjs.c.a();
        this.f = aVar;
        if (aVar.f()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qD", "0");
            return;
        }
        this.f = new com.xunmeng.pinduoduo.fastjs.c.c();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073qE", "0");
    }

    public void c() {
        FileSeparateProvider.k.l(this.f);
    }

    public com.android.meco.base.b.h d() {
        if (e && !MecoApiProviderImpl.m().j()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qF", "0");
            return null;
        }
        return FileSeparateProvider.k.o();
    }

    private m() {
        if (e && !MecoApiProviderImpl.m().j()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qB", "0");
        } else if (!com.android.meco.base.utils.i.a(NewBaseApplication.getContext())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qC", "0");
        } else {
            g();
            if (!f14929a) {
                c();
            }
        }
    }

    public static m b() {
        return a.f14930a;
    }
}

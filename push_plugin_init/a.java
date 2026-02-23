package com.xunmeng.pinduoduo.push_plugin_init;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.di_framework.a.c;
import com.xunmeng.di_framework.interfaces.IInfoProvider;
import com.xunmeng.pinduoduo.push_plugin_init.interfaces.CommonConst;
import com.xunmeng.pinduoduo.push_plugin_init.interfaces.IPushPlugin;
import com.xunmeng.router.Router;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f19646a = CommonConst.getTag("PluginDelegate");
    private static volatile a i;
    public final AtomicReference<IPushPlugin> b = new AtomicReference<>();
    private final AtomicBoolean j = new AtomicBoolean(false);
    public final AtomicReference<String> c = new AtomicReference<>();

    public static a e() {
        if (i == null) {
            synchronized (a.class) {
                if (i == null) {
                    i = new a();
                }
            }
        }
        return i;
    }

    public String d() {
        return this.c.get();
    }

    public void f() {
        if (this.j.compareAndSet(false, true)) {
            Logger.logI(f19646a, "\u0005\u00074C5", "0");
            b.a();
            c.c(com.xunmeng.di_framework.a.b.h().i("com.xunmeng.pinduoduo.push_plugin.PushPlugin").h("com.xunmeng.pinduoduo.PushComp").k(true).m(true).l(true).j(new com.xunmeng.di_framework.interfaces.a() { // from class: com.xunmeng.pinduoduo.push_plugin_init.a.1
                @Override // com.xunmeng.di_framework.interfaces.a
                public void c(Object obj, com.xunmeng.di_framework.info.b bVar) {
                    boolean z;
                    try {
                        boolean b = c.b("com.xunmeng.pinduoduo.PushComp");
                        if (obj != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str = a.f19646a;
                        Logger.logI(str, "[Load] loadInfo: " + bVar.toString(), "0");
                        b.b(b, bVar.f2656a.getCode(), z);
                        if (z) {
                            String version = ((IInfoProvider) Router.build("IInfoProviderRouter").getGlobalService(IInfoProvider.class)).getVersion("push_biz_plugin");
                            a.this.c.set(version);
                            if (a.this.g()) {
                                IPushPlugin iPushPlugin = (IPushPlugin) obj;
                                iPushPlugin.onCreate();
                                a.this.b.set(iPushPlugin);
                                com.xunmeng.pinduoduo.market_ad_common.tracker.a.j(true, "push_biz_plugin", a.this.c.get(), null);
                            } else {
                                String str2 = a.f19646a;
                                Logger.logI(str2, "[Load] ver x" + version, "0");
                                a.this.b.set(null);
                                com.xunmeng.pinduoduo.market_ad_common.tracker.a.j(false, "push_biz_plugin", a.this.c.get(), "ver x");
                            }
                        } else {
                            Logger.logW(a.f19646a, "\u0005\u00074C4", "0");
                            com.xunmeng.pinduoduo.market_ad_common.tracker.a.j(false, "push_biz_plugin", null, "pushPlugin null");
                        }
                    } catch (Throwable th) {
                        try {
                            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(th);
                        } catch (Throwable unused) {
                        }
                    }
                }
            }).o());
            return;
        }
        Logger.logD(f19646a, "\u0005\u00074C7", "0");
    }

    public boolean g() {
        int i2;
        String stringValue = AbTest.getStringValue("ab_mrs_plugin_min_ver_7000", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(stringValue)) {
            String d = d();
            if (!TextUtils.isEmpty(d)) {
                i2 = com.xunmeng.pinduoduo.basekit.commonutil.b.e(d, 0);
            } else {
                i2 = 0;
            }
            if (i2 < com.xunmeng.pinduoduo.basekit.commonutil.b.e(stringValue, 0)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public Object h(String str) {
        IPushPlugin iPushPlugin = this.b.get();
        if (iPushPlugin != null) {
            return iPushPlugin.getService(str);
        }
        return null;
    }

    private a() {
    }
}

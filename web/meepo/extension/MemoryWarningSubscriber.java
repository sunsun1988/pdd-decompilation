package com.xunmeng.pinduoduo.web.meepo.extension;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.aimi.android.hybrid.module.AMNotification;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.web.meepo.event.OnWebViewInitEvent;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MemoryWarningSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnDestroyEvent, OnWebViewInitEvent {
    private static boolean enable = false;
    private static boolean firstInit = true;
    private ComponentCallbacks2 componentCallbacks2;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        if (enable && this.componentCallbacks2 != null && this.page != null && this.page.m() != null) {
            this.page.m().unregisterComponentCallbacks(this.componentCallbacks2);
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
        if (firstInit) {
            firstInit = false;
            boolean g = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_enable_memory_warning", "false"));
            enable = g;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Uf\u0005\u0007%b", "0", Boolean.valueOf(g));
        }
    }

    @Override // com.xunmeng.pinduoduo.web.meepo.event.OnWebViewInitEvent
    public void onWebViewInit(final Page page) {
        if (enable && this.componentCallbacks2 == null) {
            this.componentCallbacks2 = new ComponentCallbacks2() { // from class: com.xunmeng.pinduoduo.web.meepo.extension.MemoryWarningSubscriber.1
                @Override // android.content.ComponentCallbacks2
                public void onTrimMemory(int i) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ue\u0005\u0007%d", "0", Integer.valueOf(i));
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("level", i);
                        AMNotification.get().sendNotification(page.p(), "onMemoryWarning", jSONObject);
                    } catch (Throwable th) {
                        Logger.e("Uno.MemoryWarningSubscriber", "onTrimMemory", th);
                    }
                }

                @Override // android.content.ComponentCallbacks
                public void onConfigurationChanged(Configuration configuration) {
                }

                @Override // android.content.ComponentCallbacks
                public void onLowMemory() {
                }
            };
            if (page != null && page.m() != null) {
                page.m().registerComponentCallbacks(this.componentCallbacks2);
            }
        }
    }
}

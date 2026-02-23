package com.xunmeng.pinduoduo.effect.debug.api;

import com.xunmeng.pinduoduo.effect.e_component.a.b;
import com.xunmeng.pinduoduo.effect.e_component.utils.Reflector;
import com.xunmeng.pinduoduo.effect.plugin.a;
import com.xunmeng.pinduoduo.effect.plugin.d;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DebugPlugin implements a<DebugService> {
    public static final DebugPlugin instance = new DebugPlugin();

    /* renamed from: a  reason: collision with root package name */
    private a<DebugService> f14385a;

    @Override // com.xunmeng.pinduoduo.effect.plugin.a
    public synchronized int prepareIfNeed(long j) {
        a<DebugService> aVar = this.f14385a;
        if (aVar != null) {
            return aVar.prepareIfNeed(j);
        }
        return 0;
    }

    private DebugPlugin() {
        try {
            this.f14385a = (a) Reflector.f("com.xunmeng.pinduoduo.effect.plugin.impl.PluginLoader").i(String.class, d.class, Class.class).j(b.a("DebugService"), new d("DebugService", "com.xunmeng.pinduoduo.effect.debug.tool.plugin", "com.xunmeng.pinduoduo.effect.effect_debug_tool.DefaultDebugService"), DebugService.class);
        } catch (Exception e) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().l(b.a("DebugService"), e);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xunmeng.pinduoduo.effect.plugin.a
    public DebugService getService() {
        a<DebugService> aVar = this.f14385a;
        if (aVar != null) {
            return aVar.getService();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.effect.plugin.b
    public void onServiceAvailable(DebugService debugService) {
    }
}

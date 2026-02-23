package com.xunmeng.pinduoduo.effectservice.service;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class c {
    @Deprecated
    public static b a() {
        try {
            return (b) Class.forName("com.xunmeng.pinduoduo.effectserivce_plugin.legacy.EffectServiceFactory").getDeclaredMethod("getEffectService", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void b(b bVar, com.xunmeng.pinduoduo.effectservice.d.b bVar2) {
    }
}

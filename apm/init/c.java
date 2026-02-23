package com.xunmeng.pinduoduo.apm.init;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements com.xunmeng.pinduoduo.apm.a.a.a {
    @Override // com.xunmeng.pinduoduo.apm.a.a.a
    public boolean a() {
        return PddPapmHelper.h("papm_enable_binder_thread_monitor_8080", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.a.a.a
    public com.xunmeng.pinduoduo.apm.a.b b() {
        return (com.xunmeng.pinduoduo.apm.a.b) com.xunmeng.pinduoduo.apm.common.utils.g.d(com.xunmeng.pinduoduo.e.i.b("papm_binder_thread_monitor_config_8080", com.pushsdk.a.d), com.xunmeng.pinduoduo.apm.a.b.class);
    }
}

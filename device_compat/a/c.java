package com.xunmeng.pinduoduo.device_compat.a;

import com.xunmeng.pinduoduo.permission.PermissionManager;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements b {
    @Override // com.xunmeng.pinduoduo.device_compat.a.b
    public com.xunmeng.pinduoduo.device_compat.d.a a() {
        return new com.aimi.android.common.push.a();
    }

    @Override // com.xunmeng.pinduoduo.device_compat.a.b
    public com.xunmeng.pinduoduo.device_compat.b.a b() {
        return new PermissionManager();
    }

    @Override // com.xunmeng.pinduoduo.device_compat.a.b
    public com.xunmeng.pinduoduo.device_compat.shortcut.a c() {
        return new com.xunmeng.pinduoduo.shortcut.a();
    }

    @Override // com.xunmeng.pinduoduo.device_compat.a.b
    public com.xunmeng.pinduoduo.device_compat.e.a d() {
        return new com.xunmeng.pinduoduo.service_hook.a();
    }
}

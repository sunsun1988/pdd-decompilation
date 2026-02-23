package com.xunmeng.pinduoduo.adapter_sdk.permission;

import com.xunmeng.pinduoduo.permission.scene_manager.a;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotPermissionCheckBuilder {
    final a permissionCheckBuilder = new a();

    public static BotPermissionCheckBuilder build() {
        return new BotPermissionCheckBuilder();
    }

    public BotPermissionCheckBuilder permissions(String... strArr) {
        this.permissionCheckBuilder.b(strArr);
        return this;
    }

    public BotPermissionCheckBuilder readStorage() {
        this.permissionCheckBuilder.c();
        return this;
    }

    public BotPermissionCheckBuilder scene(String str) {
        this.permissionCheckBuilder.a(str);
        return this;
    }

    public BotPermissionCheckBuilder writeStorage() {
        this.permissionCheckBuilder.d();
        return this;
    }
}

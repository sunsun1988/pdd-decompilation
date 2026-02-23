package com.xunmeng.pinduoduo.adapter_sdk.permission;

import com.xunmeng.pinduoduo.permission.scene_manager.f;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotScenePermissionChecker {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class CheckResult {
        public static int PARAM_ERROR = f.a.f19056a;
        public static int SCENE_ERROR = f.a.b;
        public static int NO_PERMISSION = f.a.c;
        public static int HAS_PERMISSION = f.a.d;
    }

    public static int hasPermission(BotPermissionCheckBuilder botPermissionCheckBuilder) {
        return f.a(botPermissionCheckBuilder.permissionCheckBuilder);
    }
}

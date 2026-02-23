package com.xunmeng.pinduoduo.adapter_sdk.permission;

import com.xunmeng.pinduoduo.permission.scene_manager.j;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotScenePermissionRequester {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class BotRefuseMode {
        public static int CALLBACK_FAIL = j.a.f19061a;
        public static int FORWARD_GRANT = j.a.b;
        public static int SETTING_DIALOG = j.a.c;
    }

    public static void requestPermission(BotPermissionRequestBuilder botPermissionRequestBuilder) {
        j.c(botPermissionRequestBuilder.permissionRequestBuilder);
    }
}

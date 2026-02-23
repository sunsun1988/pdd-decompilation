package com.xunmeng.pinduoduo.friend.i;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    public static void a(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_friend").f();
        f.putBoolean("phone_number_bind_tip_closed" + z + com.aimi.android.common.auth.b.g(), true);
    }

    public static boolean b(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_friend").f();
        return f.getBoolean("phone_number_bind_tip_closed" + z + com.aimi.android.common.auth.b.g(), false);
    }

    public static boolean c() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        return f.getBoolean("moments_can_withdraw_request" + com.aimi.android.common.auth.b.g(), false);
    }
}

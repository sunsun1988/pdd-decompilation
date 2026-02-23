package com.xunmeng.pinduoduo.app_push_empower.stark_notification.a;

import com.xunmeng.pinduoduo.app_push_empower.stark_notification.main.StarkOption;
import com.xunmeng.pinduoduo.helper.NotificationHelper;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends a {
    private final com.xunmeng.pinduoduo.app_push_base.a.b f = com.xunmeng.pinduoduo.app_push_base.a.b.a("Start.LockShowInterceptor");
    private final boolean g;

    public static c e(StarkOption starkOption) {
        return new c(starkOption.isLockShow());
    }

    @Override // com.xunmeng.pinduoduo.app_push_empower.stark_notification.a.a
    public void a(NotificationHelper.Builder builder, b bVar) {
        int i;
        com.xunmeng.pinduoduo.app_push_base.a.b bVar2 = this.f;
        bVar2.b("[onMakeBuilder] set lock show:" + this.g);
        if (this.g) {
            i = 1;
        } else {
            i = -1;
        }
        builder.setVisibility(i);
    }

    private c(boolean z) {
        this.g = z;
    }
}

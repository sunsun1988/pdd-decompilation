package com.xunmeng.pinduoduo.push;

import android.content.Context;

/* loaded from: classes5.dex */
public abstract /* synthetic */ class g {
    @Deprecated
    public static void a(IPushUtils iPushUtils, Context context, PushEntity pushEntity, int i) {
        iPushUtils.showNotification(context, pushEntity, i, null);
    }
}

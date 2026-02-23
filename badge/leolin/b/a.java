package com.xunmeng.pinduoduo.badge.leolin.b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static boolean a(Context context, Intent intent) {
        List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
        if (queryBroadcastReceivers == null || l.u(queryBroadcastReceivers) <= 0) {
            return false;
        }
        return true;
    }
}

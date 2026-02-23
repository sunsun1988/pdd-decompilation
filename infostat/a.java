package com.xunmeng.pinduoduo.infostat;

import android.content.Context;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static boolean a(Context context, String str) {
        return !PmmCheckPermission.needRequestPermissionPmm(context, "com.xunmeng.pinduoduo.infostat.a_0", "a", str);
    }
}

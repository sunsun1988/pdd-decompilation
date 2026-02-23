package com.xunmeng.pinduoduo.splash;

import android.content.Context;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PermissionResultTracker {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface PermissionResult {
    }

    public static void a(String str, String str2, int i) {
        Context context = NewBaseApplication.getContext();
        if (context == null) {
            return;
        }
        NewEventTrackerUtils.with(context).op(EventStat.Op.EVENT).subOp("app_authorize").append("page_sn", str).append("android_id", com.xunmeng.pinduoduo.sensitive_api.j.c.p(context, "com.xunmeng.pinduoduo.appstartup.utils.PermissionResultTracker")).append("feature", str2).append("is_authorize", Integer.toString(i)).track();
    }
}

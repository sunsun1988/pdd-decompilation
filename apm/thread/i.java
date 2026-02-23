package com.xunmeng.pinduoduo.apm.thread;

import android.content.Context;
import com.xunmeng.pinduoduo.threadpool.aw;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {
    public static void a(boolean z, Context context, String str) {
        aw.g(com.aimi.android.common.build.a.R, context, str);
        if (b() || aw.e) {
            a.c();
        }
        if (aw.e) {
            e.b(context);
        }
    }

    static boolean b() {
        return com.xunmeng.pinduoduo.threadpool.a.b("ab_enable_asynctask_replacer_61000", false);
    }
}

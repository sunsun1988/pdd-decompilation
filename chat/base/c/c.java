package com.xunmeng.pinduoduo.chat.base.c;

import android.view.View;
import com.xunmeng.pinduoduo.util.aa;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static long c;
    private static int d;
    private static boolean e = com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_new_fast_click_6060", true);

    public static synchronized boolean a(View view) {
        boolean b;
        synchronized (c.class) {
            b = b(500L, view);
        }
        return b;
    }

    public static synchronized boolean b(long j, View view) {
        int q;
        boolean z;
        synchronized (c.class) {
            if (e) {
                long currentTimeMillis = System.currentTimeMillis();
                long j2 = currentTimeMillis - c;
                if (view == null) {
                    q = 0;
                } else {
                    q = com.xunmeng.pinduoduo.aop_defensor.l.q(view);
                }
                if (q == d) {
                    z = true;
                } else {
                    z = false;
                }
                d = q;
                if (z && 0 < j2 && j2 < j) {
                    return true;
                }
                c = currentTimeMillis;
                return false;
            }
            return aa.b(j);
        }
    }
}

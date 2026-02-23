package com.xunmeng.pinduoduo.l.a;

import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements b {
    private boolean b(List<com.xunmeng.pinduoduo.l.d.a> list) {
        int u;
        if (list != null && (u = l.u(list)) >= 3) {
            int i = u - 1;
            int i2 = u - 3;
            long j = ((com.xunmeng.pinduoduo.l.d.a) l.y(list, i)).b - ((com.xunmeng.pinduoduo.l.d.a) l.y(list, i2)).b;
            if (j < 1000) {
                return true;
            }
            int i3 = u - 2;
            return c(((com.xunmeng.pinduoduo.l.d.a) l.y(list, i)).f16731a, ((com.xunmeng.pinduoduo.l.d.a) l.y(list, i3)).f16731a) && c(((com.xunmeng.pinduoduo.l.d.a) l.y(list, i3)).f16731a, ((com.xunmeng.pinduoduo.l.d.a) l.y(list, i2)).f16731a) && j < 3000;
        }
        return false;
    }

    private boolean c(Throwable th, Throwable th2) {
        return l.R(Log.getStackTraceString(th), Log.getStackTraceString(th2));
    }

    @Override // com.xunmeng.pinduoduo.l.a.b
    public boolean a(List<com.xunmeng.pinduoduo.l.d.a> list, int i, Thread thread, Throwable th) {
        return !b(list);
    }
}

package com.xunmeng.pinduoduo.pdd_bandage.a;

import android.content.res.Resources;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements com.xunmeng.pinduoduo.l.b.d {
    private boolean b(Throwable th) {
        String r;
        return th != null && (th instanceof Resources.NotFoundException) && (r = l.r(th)) != null && r.startsWith("Unable to find resource ID");
    }

    @Override // com.xunmeng.pinduoduo.l.b.d
    public boolean a(Thread thread, Throwable th) {
        if (b(th)) {
            com.xunmeng.pinduoduo.l.c.c(th);
            return true;
        }
        return false;
    }
}

package com.xunmeng.pinduoduo.pdd_bandage.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements com.xunmeng.pinduoduo.l.b.d {
    @Override // com.xunmeng.pinduoduo.l.b.d
    public boolean a(Thread thread, Throwable th) {
        if (TextUtils.equals(l.r(th), "Attempt to invoke interface method 'void com.huawei.contentsensor.a$b.d(android.content.ComponentName)' on a null object reference") && (th instanceof NullPointerException)) {
            com.xunmeng.pinduoduo.l.c.c(th);
            com.xunmeng.pinduoduo.l.c.a(th);
            return true;
        }
        return false;
    }
}

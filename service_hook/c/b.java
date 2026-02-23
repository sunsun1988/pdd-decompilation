package com.xunmeng.pinduoduo.service_hook.c;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.service_hook.c;
import com.xunmeng.pinduoduo.service_hook.d;
import com.xunmeng.pinduoduo.service_hook.f.e;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements c.a {
    @Override // com.xunmeng.pinduoduo.service_hook.c.a
    public d a(String str, String str2, d dVar, Object obj, Object obj2, Method method, Object[] objArr) {
        if (TextUtils.equals(str2, "com.android.internal.telephony.ITelephonyRegistry") && l.S("listenForSubscriber", method.getName()) && com.xunmeng.pinduoduo.service_hook.b.a()) {
            return e.a(obj, obj2, method, objArr, dVar);
        }
        return dVar;
    }
}

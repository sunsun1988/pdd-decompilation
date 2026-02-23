package com.xunmeng.pinduoduo.y;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    private Object f26277a;

    public b(Object obj) {
        this.f26277a = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (!TextUtils.equals("reportSizeConfigurations", method.getName()) && !TextUtils.equals("isTopOfTask", method.getName())) {
            try {
                return method.invoke(this.f26277a, objArr);
            } catch (InvocationTargetException e) {
                if (e.getCause() == null) {
                    throw e;
                }
                throw e.getCause();
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073uQ", "0");
        try {
            return method.invoke(this.f26277a, objArr);
        } catch (InvocationTargetException e2) {
            if (e2.getCause() instanceof IllegalArgumentException) {
                ThrowableExtension.printStackTrace(e2);
                Logger.logE("Pdd.Bandage_reportSizeConfigurations", "catch exception:" + e2.toString(), "0");
                com.xunmeng.pinduoduo.apm.crash.core.a.l().v(e2);
                if (TextUtils.equals("isTopOfTask", method.getName())) {
                    return true;
                }
                return null;
            } else if (e2.getCause() == null) {
                throw e2;
            } else {
                throw e2.getCause();
            }
        }
    }
}

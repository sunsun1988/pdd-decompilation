package com.xunmeng.pinduoduo.service_hook.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.service_hook.SystemServiceHooker;
import com.xunmeng.pinduoduo.service_hook.d;
import com.xunmeng.pinduoduo.service_hook.f;
import com.xunmeng.pinduoduo.service_hook.i;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends i {
    private boolean b;
    private boolean c;

    @Override // com.xunmeng.pinduoduo.service_hook.i
    protected d a(Object obj, Object obj2, Method method, Object[] objArr) throws Throwable {
        d dVar = new d();
        if (method == null) {
            return dVar;
        }
        if (this.b) {
            f.a("IBluetooth", method.getName(), SystemServiceHooker.arrayToString(objArr));
        }
        Logger.logI(SystemServiceHooker.TAG, "BluetoothAdapterInvocationHandler invoke " + method.getName() + " args " + SystemServiceHooker.arrayToString(objArr), "0");
        method.getName().hashCode();
        return dVar;
    }

    public a(boolean z, boolean z2) {
        this.b = false;
        this.c = z;
        this.b = z2;
    }
}

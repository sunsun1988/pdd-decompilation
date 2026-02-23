package com.xunmeng.pinduoduo.service_hook.c;

import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.service_hook.SystemServiceHooker;
import com.xunmeng.pinduoduo.service_hook.c;
import com.xunmeng.pinduoduo.service_hook.d;
import com.xunmeng.pinduoduo.service_hook.f;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements c.a {
    private String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        return i.a(str, l.o(str, ".") + 1);
    }

    @Override // com.xunmeng.pinduoduo.service_hook.c.a
    public d a(String str, String str2, d dVar, Object obj, Object obj2, Method method, Object[] objArr) {
        f.a(b(str2), method.getName(), SystemServiceHooker.arrayToString(objArr));
        if (TextUtils.equals("android.bluetooth.IBluetoothManager", str2) && TextUtils.equals("registerAdapter", method.getName())) {
            try {
                Object invoke = method.invoke(obj, objArr);
                if (invoke != null) {
                    com.xunmeng.pinduoduo.service_hook.a.a aVar = new com.xunmeng.pinduoduo.service_hook.a.a(false, true);
                    Class<?> cls = Class.forName("android.bluetooth.IBluetooth");
                    aVar.e(invoke);
                    dVar.b(true);
                    dVar.d((IBinder) Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{IBinder.class, cls, IInterface.class}, aVar));
                }
            } catch (Throwable th) {
                Logger.e(SystemServiceHooker.TAG, "BluetoothManagerInvocationHandler Hook registerAdapter Failed", th);
                dVar.b(false);
                dVar.d(null);
            }
        }
        return dVar;
    }
}

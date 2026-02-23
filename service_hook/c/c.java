package com.xunmeng.pinduoduo.service_hook.c;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.j;
import com.xunmeng.pinduoduo.service_hook.SystemServiceHooker;
import com.xunmeng.pinduoduo.service_hook.c;
import com.xunmeng.pinduoduo.service_hook.d;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements c.a {
    @Override // com.xunmeng.pinduoduo.service_hook.c.a
    public d a(String str, String str2, d dVar, Object obj, Object obj2, Method method, Object[] objArr) {
        if (TextUtils.equals(str2, "android.net.wifi.IWifiManager")) {
            String name = method.getName();
            char c = 65535;
            int i = l.i(name);
            if (i != -1437827709) {
                if (i != -703033767) {
                    if (i == 977831330 && l.R(name, "getConnectionInfo")) {
                        c = 0;
                    }
                } else if (l.R(name, "getConfiguredNetworks")) {
                    c = 2;
                }
            } else if (l.R(name, "getScanResults")) {
                c = 1;
            }
            if (c != 0) {
                if ((c == 1 || c == 2) && b()) {
                    dVar.b(true);
                    dVar.d(null);
                    Logger.logI(SystemServiceHooker.TAG, "hook " + name + " return cache on app background", "0");
                }
            } else if (b()) {
                dVar.b(true);
                dVar.d(j.o("WifiServiceInvocationHandler"));
                Logger.logI(SystemServiceHooker.TAG, "hook " + name + " return cache on app background", "0");
            }
        }
        return dVar;
    }

    private boolean b() {
        if (com.xunmeng.pinduoduo.service_hook.b.b() && !AppUtils.a(NewBaseApplication.getContext())) {
            return true;
        }
        return false;
    }
}

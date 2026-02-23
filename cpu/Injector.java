package com.xunmeng.pinduoduo.cpu;

import android.content.Context;
import com.aimi.android.common.util.k;
import com.bytedance.android.bytehook.ByteHook;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Injector {
    private static volatile boolean c;

    private static native List<ThreadConsumption> GetDiedThreadConsumptions();

    private static native void StartHook();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized boolean a(Context context) {
        synchronized (Injector.class) {
            if (c) {
                return true;
            }
            if (ByteHook.c() == 0) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073ft", "0");
                if (k.r(context, "apm_cpu")) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073fu", "0");
                    k.n(context, "apm_cpu");
                    StartHook();
                    c = true;
                    return true;
                }
                com.xunmeng.pinduoduo.dynamic_so.d.h(Collections.singletonList("apm_cpu"), new d.a() { // from class: com.xunmeng.pinduoduo.cpu.Injector.1
                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onFailed(String str, String str2) {
                        Logger.logE("Injector", "onFailed " + str + " msg: " + str2, "0");
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onReady(String str) {
                        Logger.logI("Injector", "onReady " + str, "0");
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onLocalSoCheckEnd(boolean z, List list) {
                        v.a(this, z, list);
                    }
                });
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073fO", "0");
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<ThreadConsumption> b() {
        if (c) {
            try {
                return GetDiedThreadConsumptions();
            } catch (Throwable unused) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073g3", "0");
            }
        }
        return new ArrayList();
    }
}

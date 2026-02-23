package com.xunmeng.pinduoduo.sensitive_api_hook;

import android.content.Context;
import com.aimi.android.common.util.k;
import com.bytedance.android.bytehook.ByteHook;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SensitiveApiHook {
    private static volatile boolean c;

    private static native void init();

    private static native void isDebugNative(boolean z);

    private static native void setEnableNative(boolean z);

    public static synchronized boolean a(Context context) {
        synchronized (SensitiveApiHook.class) {
            if (c) {
                return true;
            }
            Logger.logE(a.d, "\u0005\u00074N6", "0");
            int c2 = ByteHook.c();
            Logger.logE("Pdd.SAHook", "hook ret:" + c2, "0");
            if (c2 == 0) {
                k.n(NewBaseApplication.getContext(), "pdd_sa_hook");
                init();
                c = true;
                return true;
            }
            return false;
        }
    }

    public static void b(boolean z) {
        if (c) {
            setEnableNative(z);
        }
    }
}

package com.xunmeng.pinduoduo.apm.f;

import android.os.Build;
import android.os.Process;
import com.xunmeng.pinduoduo.apm.common.b;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static int b = -1;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0367a {
        boolean a(String str);
    }

    public static synchronized boolean a(InterfaceC0367a interfaceC0367a) {
        synchronized (a.class) {
            int i = b;
            boolean z = true;
            if (i != -1) {
                if (i != 1) {
                    z = false;
                }
                b.d("Papm.FPUnwind", "init res: " + z);
                return z;
            } else if (Build.VERSION.SDK_INT < 23) {
                b = 0;
                b.d("Papm.FPUnwind", "init fail, not support build < n.");
                return false;
            } else if (!Process.is64Bit()) {
                b = 0;
                b.d("Papm.FPUnwind", "init fail, not support 32 bit device.");
                return false;
            } else {
                boolean a2 = interfaceC0367a.a("FPUnwind");
                b.d("Papm.FPUnwind", "loadSo res: " + a2);
                if (a2) {
                    b = 1;
                }
                if (b != 1) {
                    z = false;
                }
                b.d("Papm.FPUnwind", "init res: " + z);
                return z;
            }
        }
    }
}

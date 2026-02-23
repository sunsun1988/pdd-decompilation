package com.xunmeng.pinduoduo.volantis.kenithelper.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Environment;
import android.os.StatFs;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.n;
import com.xunmeng.pinduoduo.volantis.kenithelper.b.d;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static boolean e;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.volantis.kenithelper.b.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public interface InterfaceC0930a {
            void a();
        }

        public a(Context context, final InterfaceC0930a interfaceC0930a) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            n.a(context, new BroadcastReceiver() { // from class: com.xunmeng.pinduoduo.volantis.kenithelper.b.d_4$a_4$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    String action;
                    d.a.InterfaceC0930a interfaceC0930a2;
                    if (intent == null) {
                        action = com.pushsdk.a.d;
                    } else {
                        action = intent.getAction();
                    }
                    com.xunmeng.pinduoduo.volantis.kenithelper.a.b.a("Kenit.Utils", "ScreenReceiver action [%s] " + action);
                    if (l.R("android.intent.action.SCREEN_OFF", action) && (interfaceC0930a2 = interfaceC0930a) != null) {
                        interfaceC0930a2.a();
                    }
                    n.c(context2, this);
                }
            }, intentFilter);
        }
    }

    @Deprecated
    public static boolean d(long j) {
        long j2;
        long j3;
        StatFs statFs;
        try {
            statFs = new StatFs(Environment.getDataDirectory().getPath());
            j2 = statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (Exception unused) {
            j2 = 0;
        }
        try {
            j3 = statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Exception unused2) {
            j3 = 0;
            if (j3 == 0) {
            }
            return false;
        }
        if (j3 == 0 && j2 > j) {
            return true;
        }
        return false;
    }

    public static int b(long j, int i) {
        if (a()) {
            return -20;
        }
        if (i < 45) {
            return -22;
        }
        if (!d(j)) {
            return -21;
        }
        return 0;
    }

    public static boolean c(Throwable th) {
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            String className = stackTraceElement.getClassName();
            if (className != null && className.contains("de.robv.android.xposed.XposedBridge")) {
                return true;
            }
        }
        return false;
    }

    public static boolean a() {
        return false;
    }
}

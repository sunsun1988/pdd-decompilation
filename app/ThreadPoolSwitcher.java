package com.xunmeng.pinduoduo.app;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ThreadPoolSwitcher {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f6776a = {"ab_startup_thread_stat_5800"};

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class ThreadPoolSwitcherUpdateTask implements com.xunmeng.pinduoduo.appinit.annotations.a {
        @Override // com.xunmeng.pinduoduo.appinit.annotations.a
        public void run(Context context) {
            String[] strArr;
            String str;
            try {
                File file = new File(com.xunmeng.pinduoduo.sensitive_api.storage.l.a(context, SceneType.STARTUP), "StartupInternalAb");
                if (file.exists() && !file.isDirectory() && !StorageApi.a.a(file, "com.xunmeng.pinduoduo.app.ThreadPoolSwitcher$ThreadPoolSwitcherUpdateTask")) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071XB", "0");
                } else if (!file.exists() && !com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.app.ThreadPoolSwitcher$ThreadPoolSwitcherUpdateTask#run")) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071XC", "0");
                } else {
                    for (String str2 : ThreadPoolSwitcher.f6776a) {
                        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s(str2, false);
                        File file2 = new File(file, str2);
                        boolean exists = file2.exists();
                        if (s && !exists) {
                            if (!StorageApi.a(file2, "com.xunmeng.pinduoduo.app.ThreadPoolSwitcher$ThreadPoolSwitcherUpdateTask")) {
                                Logger.logW("StartupInternalAb", "StartupInternalAb update [" + str2 + "] to ON failed -> ab && !exist createNewFile failed.", "0");
                            } else {
                                Logger.logI("StartupInternalAb", "StartupInternalAb update [" + str2 + "] to ON success.", "0");
                            }
                        } else if (!s && exists) {
                            if (!StorageApi.a.a(file2, "com.xunmeng.pinduoduo.app.ThreadPoolSwitcher$ThreadPoolSwitcherUpdateTask")) {
                                Logger.logW("StartupInternalAb", "StartupInternalAb update [" + str2 + "] to OFF failed -> !ab && exist delete failed.", "0");
                            } else {
                                Logger.logI("StartupInternalAb", "StartupInternalAb update [" + str2 + "] to OFF success.", "0");
                            }
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append("StartupInternalAb update [");
                            sb.append(str2);
                            sb.append("] not changed, remain ");
                            if (exists) {
                                str = "ON";
                            } else {
                                str = "OFF";
                            }
                            sb.append(str);
                            Logger.logI("StartupInternalAb", sb.toString(), "0");
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.e("StartupInternalAb", th);
            }
        }
    }

    public static boolean b(Context context, String str) {
        boolean G = com.xunmeng.pinduoduo.aop_defensor.l.G(new File(new File(com.xunmeng.pinduoduo.sensitive_api.storage.l.a(context, SceneType.STARTUP), "StartupInternalAb"), str));
        Logger.logI("StartupInternalAb", str + " -> " + G, "0");
        return G;
    }
}

package com.xunmeng.pinduoduo.fastjs.main;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.webkit.WebView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {
    public static void a(String str, boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            if (z) {
                boolean c = c();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073qN\u0005\u0007%b", "0", Boolean.valueOf(c));
                if (c) {
                    d();
                    return;
                }
                return;
            }
            b(str);
        }
    }

    private static void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            int n = com.xunmeng.pinduoduo.aop_defensor.l.n(str, 58);
            if (n >= 0) {
                str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, n + 1);
            }
        } else {
            str = com.pushsdk.a.d;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                str = String.valueOf(Process.myPid());
            }
            if (Build.VERSION.SDK_INT >= 28) {
                PLog.logI("Uno.FastJsApiCompat", String.format("setDataDirectorySuffixNonMainProcess: %s", str), "0");
                WebView.setDataDirectorySuffix(str);
            }
        } catch (Throwable th) {
            PLog.e("Uno.FastJsApiCompat", "setDataDirectorySuffixNonMainProcess exception", th);
        }
    }

    private static void d() {
        try {
            e(new File(com.xunmeng.pinduoduo.sensitive_api.storage.l.c(NewBaseApplication.getContext(), SceneType.SYS_WEB).getAbsolutePath() + File.separator + "webview_data.lock"));
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073rw", "0");
            e(new File(NewBaseApplication.getContext().getDataDir().getAbsolutePath() + File.separator + "app_meco_webview_meco" + File.separator + "webview_data.lock"));
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073sc", "0");
        } catch (Throwable th) {
            PLog.e("Uno.FastJsApiCompat", "tryLockOrRecreateData, caught: ", th);
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x006e: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:34:0x006e */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void e(java.io.File r8) {
        /*
            java.lang.String r0 = "tryLockOrRecreateFile, randomAccessFile.close"
            java.lang.String r1 = "Uno.FastJsApiCompat"
            boolean r2 = com.xunmeng.pinduoduo.aop_defensor.l.G(r8)
            if (r2 == 0) goto L7a
            r2 = 0
            r3 = 1
            r4 = 0
            java.io.RandomAccessFile r5 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            java.lang.String r6 = "rw"
            r5.<init>(r8, r6)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            java.nio.channels.FileChannel r2 = r5.getChannel()     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L6d
            java.nio.channels.FileLock r2 = r2.tryLock()     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L6d
            if (r2 == 0) goto L23
            r2.close()     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L6d
            r8 = 0
            goto L2b
        L23:
            boolean r2 = f(r8)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L6d
            g(r8, r2)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L6d
            r8 = 1
        L2b:
            r5.close()     // Catch: java.lang.Throwable -> L2f
            goto L5b
        L2f:
            r2 = move-exception
            com.tencent.mars.xlog.PLog.e(r1, r0, r2)
            goto L5b
        L34:
            r2 = move-exception
            goto L3c
        L36:
            r8 = move-exception
            goto L6f
        L38:
            r5 = move-exception
            r7 = r5
            r5 = r2
            r2 = r7
        L3c:
            java.lang.String r6 = "tryLockOrRecreateFile"
            com.tencent.mars.xlog.PLog.e(r1, r6, r2)     // Catch: java.lang.Throwable -> L6d
            boolean r2 = com.xunmeng.pinduoduo.aop_defensor.l.G(r8)     // Catch: java.lang.Throwable -> L6d
            if (r2 == 0) goto L4c
            boolean r2 = f(r8)     // Catch: java.lang.Throwable -> L6d
            goto L4d
        L4c:
            r2 = 0
        L4d:
            g(r8, r2)     // Catch: java.lang.Throwable -> L6d
            if (r5 == 0) goto L5a
            r5.close()     // Catch: java.lang.Throwable -> L56
            goto L5a
        L56:
            r8 = move-exception
            com.tencent.mars.xlog.PLog.e(r1, r0, r8)
        L5a:
            r8 = 1
        L5b:
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            r0[r4] = r8
            java.lang.String r8 = ""
            java.lang.String r1 = "\u0005\u00073sU\u0005\u0007%b"
            java.lang.String r2 = "0"
            com.tencent.mars.xlog.PLog.logI(r8, r1, r2, r0)
            goto L7a
        L6d:
            r8 = move-exception
            r2 = r5
        L6f:
            if (r2 == 0) goto L79
            r2.close()     // Catch: java.lang.Throwable -> L75
            goto L79
        L75:
            r2 = move-exception
            com.tencent.mars.xlog.PLog.e(r1, r0, r2)
        L79:
            throw r8
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.fastjs.main.i.e(java.io.File):void");
    }

    private static boolean f(File file) {
        if (file != null && com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            return com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file, "com.xunmeng.pinduoduo.fastjs.main.FastJsApiCompat");
        }
        return false;
    }

    private static void g(File file, boolean z) {
        if (z) {
            try {
                if (!file.exists()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073tz\u0005\u0007%b", "0", Boolean.valueOf(StorageApi.a(file, "com.xunmeng.pinduoduo.fastjs.main.a_0")));
                }
            } catch (Exception e) {
                PLog.e("Uno.FastJsApiCompat", "createFile", e);
            }
        }
    }

    private static boolean c() {
        return AbTest.instance().isFlowControl("ab_enable_lock_recreate_web_data_5830", true);
    }
}

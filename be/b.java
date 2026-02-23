package com.xunmeng.pinduoduo.be;

import android.content.Context;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.tencent.mars.xlog.XLogListenerManager;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static int a(Context context, String str, boolean z, String str2, boolean z2) {
        File filesDir;
        String str3;
        String str4;
        int initWithDefaultPublicKey;
        try {
            if (context.getFilesDir() == null) {
                str3 = null;
            } else {
                str3 = filesDir.getPath() + File.separator + "xlog";
            }
            String str5 = str3;
            try {
                PLog.USE_THREAD_LOCAL_FORMATTER = new File(str5 + File.separator + "abtest").exists();
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                PLog.USE_THREAD_LOCAL_FORMATTER = false;
            }
            if (!str.contains(":")) {
                str4 = "pinduoduo";
            } else {
                str4 = "pinduoduo_" + str.substring(str.indexOf(":") + 1);
            }
            if (z) {
                initWithDefaultPublicKey = PLog.init(context, str, true, 0, 0, str5, str4, true, com.pushsdk.a.d);
            } else {
                initWithDefaultPublicKey = PLog.initWithDefaultPublicKey(context, str, false, 2, 0, str5, str4, false);
            }
            Log.i("XlogSetuper", String.format("openXlog mode:%s, cachePath:%s, logFilePrefix:%s", Boolean.valueOf(z), str5, str4));
            PLog.LogImp impl = PLog.getImpl();
            if (!z2 && !z) {
                PLog.setLogImp(impl);
                return initWithDefaultPublicKey;
            }
            PLog.setLogImp(new XLogListenerManager(impl));
            return initWithDefaultPublicKey;
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
            return PLog.RET_NATIVE_ERR;
        }
    }

    public static int b(Context context, String str, boolean z, String str2) {
        return a(context, str, z, str2, false);
    }

    public static int c(Context context, String str, boolean z) {
        return b(context, str, z, com.pushsdk.a.d);
    }
}

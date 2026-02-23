package com.xunmeng.pinduoduo.fastjs.utils;

import android.content.pm.PackageManager;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.view.InflateException;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    public static boolean a(Throwable th) {
        if (th == null) {
            return false;
        }
        Logger.w("FastJs.DetectSysWebViewMissing", "isSysWebViewMissing: detecting", th);
        if (th instanceof UnsatisfiedLinkError) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073rc", "0");
            return true;
        } else if (th instanceof PackageManager.NameNotFoundException) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073rd", "0");
            return true;
        } else if (th instanceof AndroidRuntimeException) {
            if (Log.getStackTraceString(th).contains("MissingWebViewPackageException")) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073re", "0");
                return true;
            }
            return false;
        } else if ((th instanceof InflateException) && Log.getStackTraceString(th).contains("No WebView installed")) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073rL", "0");
            return true;
        } else {
            return false;
        }
    }
}

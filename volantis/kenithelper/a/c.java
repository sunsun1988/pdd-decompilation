package com.xunmeng.pinduoduo.volantis.kenithelper.a;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import xmg.mobilebase.kenit.lib.util.a;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements a.InterfaceC0981a {
    @Override // xmg.mobilebase.kenit.loader.shareutil.ShareKenitLog.KenitLogImp
    public void d(String str, String str2, Object... objArr) {
        try {
            Logger.logD(str, str2, "0", objArr);
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }

    @Override // xmg.mobilebase.kenit.loader.shareutil.ShareKenitLog.KenitLogImp
    public void e(String str, String str2, Object... objArr) {
        try {
            Logger.logE(str, str2, "0", objArr);
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }

    @Override // xmg.mobilebase.kenit.loader.shareutil.ShareKenitLog.KenitLogImp
    public void i(String str, String str2, Object... objArr) {
        try {
            Logger.logI(str, str2, "0", objArr);
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }

    @Override // xmg.mobilebase.kenit.loader.shareutil.ShareKenitLog.KenitLogImp
    public void printErrStackTrace(String str, Throwable th, String str2, Object... objArr) {
        if (objArr != null) {
            try {
                str2 = String.format(str2, objArr);
            } catch (Throwable th2) {
                ThrowableExtension.printStackTrace(th2);
                return;
            }
        }
        Logger.e(str, str2, th);
    }

    @Override // xmg.mobilebase.kenit.loader.shareutil.ShareKenitLog.KenitLogImp
    public void v(String str, String str2, Object... objArr) {
        try {
            Logger.logV(str, str2, "0", objArr);
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }

    @Override // xmg.mobilebase.kenit.loader.shareutil.ShareKenitLog.KenitLogImp
    public void w(String str, String str2, Object... objArr) {
        try {
            Logger.logW(str, str2, "0", objArr);
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }
}

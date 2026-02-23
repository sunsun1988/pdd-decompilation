package com.xunmeng.pinduoduo.appstartup.b;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.FileDescriptor;
import java.util.Arrays;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.shareutil.ShareReflectUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static final IBinder[] b = {null};

    public static void a(Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072mg", "0");
        try {
            c(context);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072mh", "0");
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072mw", "0");
            e("pms shell error", th);
        }
    }

    private static void c(Context context) throws IllegalStateException {
        Parcel parcel;
        Parcel parcel2;
        Throwable th;
        IBinder d = d();
        String[] strArr = {"compile", "-f", "-m", "speed-profile", l.F(context)};
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Logger.logI("DexOptimizer", "Execute shell cmd, args: %s", "0", Arrays.toString(strArr));
            parcel = Parcel.obtain();
        } catch (Throwable th2) {
            th = th2;
            parcel = null;
            parcel2 = null;
        }
        try {
            parcel2 = Parcel.obtain();
        } catch (Throwable th3) {
            th = th3;
            parcel2 = null;
            th = th;
            try {
                throw new IllegalStateException("Failure on executing shell cmd.", th);
            } finally {
                if (parcel2 != null) {
                    parcel2.recycle();
                }
                if (parcel != null) {
                    parcel.recycle();
                }
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
        try {
            parcel.writeFileDescriptor(FileDescriptor.in);
            parcel.writeFileDescriptor(FileDescriptor.out);
            parcel.writeFileDescriptor(FileDescriptor.err);
            parcel.writeStringArray(strArr);
            parcel.writeStrongBinder(null);
            d.transact(1598246212, parcel, parcel2, 0);
            parcel2.readException();
            Logger.logI("DexOptimizer", "Execute shell cmd done.", "0", new Object[0]);
        } catch (Throwable th4) {
            th = th4;
            throw new IllegalStateException("Failure on executing shell cmd.", th);
        }
    }

    private static IBinder d() throws IllegalStateException {
        IBinder[] iBinderArr = b;
        synchronized (iBinderArr) {
            IBinder iBinder = iBinderArr[0];
            if (iBinder != null && iBinder.isBinderAlive()) {
                return iBinder;
            }
            iBinderArr[0] = (IBinder) ShareReflectUtil.findMethod(Class.forName("android.os.ServiceManager"), "getService", (Class<?>[]) new Class[]{String.class}).invoke(null, "package");
            return iBinderArr[0];
        }
    }

    private static void e(String str, Throwable th) {
        HashMap hashMap = new HashMap();
        if (th != null) {
            l.I(hashMap, "exception", th.toString());
        }
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(100).q(6666).p(str).B(hashMap).i(NewBaseApplication.getContext()).F());
    }
}

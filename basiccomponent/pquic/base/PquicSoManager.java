package com.xunmeng.pinduoduo.basiccomponent.pquic.base;

import android.content.Context;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basiccomponent.pquic.PQUIC;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PquicSoManager {

    /* renamed from: a  reason: collision with root package name */
    public static volatile SoStatus f8823a = SoStatus.NOT_LOAD;
    private static volatile boolean e = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum SoStatus {
        NOT_LOAD,
        FETCHING,
        LOAD_SUCC,
        LOAD_FAIL
    }

    public static boolean b() {
        if (SoStatus.LOAD_SUCC == f8823a) {
            return true;
        }
        return false;
    }

    public static boolean c(Context context) {
        if (SoStatus.LOAD_SUCC == f8823a) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Md", "0");
            return false;
        }
        try {
            if (com.aimi.android.common.util.k.r(context, "pquic")) {
                if (com.aimi.android.common.util.k.s(context, "pquic", true)) {
                    com.aimi.android.common.util.k.n(context, "c++_shared");
                    com.aimi.android.common.util.k.n(context, "pquic");
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072My", "0");
                    f8823a = SoStatus.LOAD_SUCC;
                    return true;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072Mz", "0");
                f8823a = SoStatus.LOAD_FAIL;
                f();
                return false;
            }
            if (SoStatus.FETCHING != f8823a) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072ML", "0");
                f8823a = SoStatus.FETCHING;
                ArrayList arrayList = new ArrayList();
                arrayList.add("pquic");
                com.xunmeng.pinduoduo.dynamic_so.d.h(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.base.PquicSoManager.1
                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onFailed(String str, String str2) {
                        Object[] objArr = new Object[2];
                        objArr[0] = str;
                        if (str2 == null) {
                            str2 = com.pushsdk.a.d;
                        }
                        objArr[1] = str2;
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072MJ\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                        PquicSoManager.f8823a = SoStatus.NOT_LOAD;
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onReady(String str) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072M9\u0005\u0007%s", "0", str);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072MC\u0005\u0007%d", "0", Integer.valueOf(PQUIC.a(NewBaseApplication.getContext())));
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onLocalSoCheckEnd(boolean z, List list) {
                        v.a(this, z, list);
                    }
                });
            }
            return false;
        } catch (Throwable th) {
            if (e) {
                Logger.logE("PquicSoManager", "load lib exception:" + Log.getStackTraceString(th), "0");
            }
            e = false;
            f8823a = SoStatus.NOT_LOAD;
            return false;
        }
    }

    public static boolean d() {
        if (SoStatus.LOAD_FAIL != f8823a) {
            return true;
        }
        return false;
    }

    private static void f() {
        com.xunmeng.pinduoduo.basiccomponent.pquic.report.d.c(0, -1, "md5 check fail", false, new HashMap(), new HashMap());
    }
}

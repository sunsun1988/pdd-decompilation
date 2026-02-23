package com.xunmeng.pinduoduo.social.common.util;

import android.app.Activity;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.popup.base.PopupState;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bj {
    public static com.xunmeng.pinduoduo.popup.highlayer.a a(Activity activity, String str, String str2) {
        return c(activity, str, str2, true, true, null);
    }

    public static com.xunmeng.pinduoduo.popup.highlayer.a c(Activity activity, String str, String str2, boolean z, boolean z2, com.xunmeng.pinduoduo.popup.highlayer.e eVar) {
        return e(activity, str, str2, null, z, z2, eVar, null);
    }

    public static com.xunmeng.pinduoduo.popup.highlayer.a d(Activity activity, String str, String str2, String str3, boolean z, com.xunmeng.pinduoduo.popup.highlayer.e eVar, com.xunmeng.pinduoduo.popup.highlayer.a.a aVar) {
        return e(activity, str, str2, str3, z, true, eVar, aVar);
    }

    public static com.xunmeng.pinduoduo.popup.highlayer.a e(Activity activity, String str, String str2, String str3, boolean z, boolean z2, com.xunmeng.pinduoduo.popup.highlayer.e eVar, com.xunmeng.pinduoduo.popup.highlayer.a.a aVar) {
        return f(activity, str, str2, str3, z, z2, null, eVar, aVar);
    }

    public static com.xunmeng.pinduoduo.popup.highlayer.a b(Activity activity, String str, String str2, String str3) {
        return f(activity, str, str2, com.pushsdk.a.d, false, true, str3, null, null);
    }

    public static com.xunmeng.pinduoduo.popup.highlayer.a f(Activity activity, String str, String str2, String str3, boolean z, boolean z2, String str4, com.xunmeng.pinduoduo.popup.highlayer.e eVar, com.xunmeng.pinduoduo.popup.highlayer.a.a aVar) {
        return g(activity, str, str2, str3, z, z2, str4, 0, eVar, aVar);
    }

    public static com.xunmeng.pinduoduo.popup.highlayer.a g(Activity activity, String str, final String str2, String str3, boolean z, boolean z2, String str4, int i, com.xunmeng.pinduoduo.popup.highlayer.e eVar, com.xunmeng.pinduoduo.popup.highlayer.a.a aVar) {
        if (!com.xunmeng.pinduoduo.util.x.a(activity)) {
            PLog.logI(str2, "\u0005\u000750p", "0");
            return null;
        }
        com.xunmeng.pinduoduo.popup.highlayer.a.b b = com.xunmeng.pinduoduo.popup.j.w().b(str);
        if (z) {
            b.l();
        } else {
            b.i();
        }
        b.k(z2);
        if (str4 != null) {
            b.c(str4);
        }
        if (!TextUtils.isEmpty(str3)) {
            b.d(str3);
        } else {
            b.d("{}");
        }
        b.o(i);
        if (aVar != null) {
            b.r(aVar);
        }
        if (eVar != null) {
            b.s(eVar);
        } else {
            b.s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.social.common.util.bj.1
                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar2, int i2, String str5) {
                    PLog.logI(str2, "\u0005\u000750o\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i2), str5);
                }

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar2, PopupState popupState, PopupState popupState2) {
                    String name;
                    String str5 = str2;
                    Object[] objArr = new Object[2];
                    String str6 = com.pushsdk.a.d;
                    if (popupState == null) {
                        name = com.pushsdk.a.d;
                    } else {
                        name = popupState.name();
                    }
                    objArr[0] = name;
                    if (popupState2 != null) {
                        str6 = popupState2.name();
                    }
                    objArr[1] = str6;
                    PLog.logI(str5, "\u0005\u000750n\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                }
            });
        }
        return b.A(activity);
    }
}

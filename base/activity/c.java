package com.xunmeng.pinduoduo.base.activity;

import android.support.v4.app.FragmentActivity;
import android.support.v4.app.SupportActivity;
import android.view.KeyEvent;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    public static void a(BaseFragmentActivity baseFragmentActivity) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Hw\u0005\u0007%s", "0", baseFragmentActivity.toString());
    }

    public static void b(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Hx", "0");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Hy\u0005\u0007%s", "0", fragmentActivity.toString());
        }
    }

    public static void c(SupportActivity supportActivity, KeyEvent keyEvent) {
        if (supportActivity != null && keyEvent != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072I2\u0005\u0007%s\u0005\u0007%d", "0", supportActivity.toString(), Integer.valueOf(keyEvent.getKeyCode()));
            keyEvent.getKeyCode();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072HD", "0");
    }
}

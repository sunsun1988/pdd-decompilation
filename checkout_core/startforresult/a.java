package com.xunmeng.pinduoduo.checkout_core.startforresult;

import android.content.Context;
import android.content.Intent;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import com.aimi.android.common.interfaces.c;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.checkout_core.a.b;
import com.xunmeng.pinduoduo.util.x;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.checkout_core.startforresult.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0568a {
        void b(int i, int i2, Intent intent);
    }

    public static OnResultFragment a(Context context) {
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        if (b.k() && !x.a(context)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000734s", "0");
            return null;
        }
        OnResultFragment b = b(fragmentActivity);
        if (b == null) {
            b = new OnResultFragment1();
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            supportFragmentManager.beginTransaction().add(b, "OnResultFragment").commitAllowingStateLoss();
            supportFragmentManager.executePendingTransactions();
            if (context instanceof c) {
                b.b((c) context);
            }
        }
        return b;
    }

    private static OnResultFragment b(FragmentActivity fragmentActivity) {
        return (OnResultFragment) fragmentActivity.getSupportFragmentManager().findFragmentByTag("OnResultFragment");
    }
}

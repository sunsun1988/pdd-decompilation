package com.xunmeng.pinduoduo.app_pay.core.signed.wxcredit;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static CreditSignFragment a(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072cC", "0");
            return null;
        }
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        if (supportFragmentManager == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072cD", "0");
            return null;
        }
        Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag("Pay.CreditSignFragmentManager");
        if (findFragmentByTag instanceof CreditSignFragment) {
            return (CreditSignFragment) findFragmentByTag;
        }
        CreditSignFragment creditSignFragment = new CreditSignFragment();
        supportFragmentManager.beginTransaction().add(creditSignFragment, "Pay.CreditSignFragmentManager").commitAllowingStateLoss();
        supportFragmentManager.executePendingTransactions();
        return creditSignFragment;
    }

    public static void b(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072de", "0");
            return;
        }
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        if (supportFragmentManager == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072df", "0");
            return;
        }
        Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag("Pay.CreditSignFragmentManager");
        if (findFragmentByTag != null && findFragmentByTag.isAdded()) {
            supportFragmentManager.beginTransaction().remove(findFragmentByTag).commitAllowingStateLoss();
        }
    }
}

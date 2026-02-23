package com.xunmeng.pinduoduo.checkout_core.a;

import android.app.Activity;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static void a(Activity activity, String str) {
        if (activity == null) {
            ToastUtil.showCustomToast(str);
        } else if (RomOsUtil.i()) {
            ToastUtil.showActivityToast(activity, str);
        } else {
            ToastUtil.showSafeToast(activity, str);
        }
    }
}

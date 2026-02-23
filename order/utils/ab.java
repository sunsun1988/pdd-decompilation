package com.xunmeng.pinduoduo.order.utils;

import android.app.Activity;
import android.content.Context;
import com.aimi.android.common.util.ToastUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ab {
    public static void a(Context context, String str) {
        if (context instanceof Activity) {
            ToastUtil.showActivityToast((Activity) context, str);
        } else {
            ToastUtil.showCustomToast(str);
        }
    }
}

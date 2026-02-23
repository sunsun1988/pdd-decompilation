package com.xunmeng.pinduoduo.basekit.c;

import android.app.Activity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static boolean a(Activity activity) {
        if (ScreenUtil.getDisplayWidth(activity) >= ScreenUtil.dip2px(600.0f)) {
            return true;
        }
        return false;
    }
}

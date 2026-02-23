package com.xunmeng.pinduoduo.activity.a.b;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static void a(Context context) {
        InputMethodManager inputMethodManager;
        boolean z;
        String str;
        if (a.b()) {
            d.a(context);
            return;
        }
        int i = 23;
        if (a.a()) {
            i = 30;
        }
        if (context == null || Build.VERSION.SDK_INT > i || (inputMethodManager = (InputMethodManager) l.P(context, "input_method")) == null) {
            return;
        }
        if (!l.R("Huawei", Build.BRAND) && (!l.R("HUAWEI", Build.BRAND) || Build.VERSION.SDK_INT != 27)) {
            z = false;
        } else {
            z = true;
        }
        String[] strArr = new String[4];
        strArr[0] = "mCurRootView";
        strArr[1] = "mServedView";
        strArr[2] = "mNextServedView";
        if (z) {
            str = "mLastSrvView";
        } else {
            str = com.pushsdk.a.d;
        }
        strArr[3] = str;
        for (int i2 = 0; i2 < 4; i2++) {
            String str2 = strArr[i2];
            if (!TextUtils.isEmpty(str2)) {
                try {
                    Field declaredField = inputMethodManager.getClass().getDeclaredField(str2);
                    if (!declaredField.isAccessible()) {
                        declaredField.setAccessible(true);
                    }
                    Object obj = declaredField.get(inputMethodManager);
                    if ((obj instanceof View) && ((View) obj).getContext() == context) {
                        declaredField.set(inputMethodManager, null);
                    }
                } catch (Throwable th) {
                    Logger.e("CleanLeakUtils", th);
                }
            }
        }
    }
}

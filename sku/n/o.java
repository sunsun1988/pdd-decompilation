package com.xunmeng.pinduoduo.sku.n;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {
    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (Build.VERSION.SDK_INT < 17) {
                return !activity.isFinishing();
            }
            return (activity.isDestroyed() || activity.isFinishing()) ? false : true;
        } else if (!(context instanceof ContextWrapper)) {
            return true;
        } else {
            return a(((ContextWrapper) context).getBaseContext());
        }
    }

    public static Activity b(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return b(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }
}

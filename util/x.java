package com.xunmeng.pinduoduo.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.support.v4.app.Fragment;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class x {
    public static boolean b(Context context) {
        if (context == null) {
            return false;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (Build.VERSION.SDK_INT >= 17) {
                return (activity.isDestroyed() || activity.isFinishing()) ? false : true;
            }
            return !activity.isFinishing();
        } else if (!(context instanceof ContextWrapper)) {
            return true;
        } else {
            return a(((ContextWrapper) context).getBaseContext());
        }
    }

    public static Activity d(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return d(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (Build.VERSION.SDK_INT >= 17) {
                return !activity.isDestroyed();
            }
            return !activity.isFinishing();
        } else if (!(context instanceof ContextWrapper)) {
            return true;
        } else {
            return a(((ContextWrapper) context).getBaseContext());
        }
    }

    public static boolean c(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isAdded();
    }
}

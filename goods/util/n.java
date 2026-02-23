package com.xunmeng.pinduoduo.goods.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.support.v4.app.Fragment;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n {
    public static boolean a(Context context) {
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

    public static Activity c(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean b(Fragment fragment) {
        return com.xunmeng.pinduoduo.util.x.c(fragment);
    }

    public static ProductDetailFragment d(Context context) {
        Activity c = c(context);
        if (c instanceof BaseActivity) {
            Fragment currentFragment = ((BaseActivity) c).currentFragment();
            if (currentFragment instanceof ProductDetailFragment) {
                return (ProductDetailFragment) currentFragment;
            }
        }
        Logger.logI("GoodsContextUtils", "get a null fragment:" + Arrays.toString(Thread.currentThread().getStackTrace()), "0");
        return null;
    }
}

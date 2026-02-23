package com.xunmeng.pinduoduo.popup.container;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {
    private static int k = i(NewBaseApplication.getContext());
    private static int l = j(NewBaseApplication.getContext());

    public static Rect e(int[] iArr) {
        if (iArr == null) {
            return new Rect(0, 0, 0, 0);
        }
        Rect rect = new Rect(0, 0, 0, 0);
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            rect.union(f(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i)));
        }
        return rect;
    }

    public static Rect f(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return new Rect(0, 0, 0, 0);
                    }
                    return d();
                }
                return c();
            }
            return b();
        }
        return a();
    }

    public static Rect a() {
        int i = k;
        return new Rect((i / 2) + 1, 0, i, l / 2);
    }

    public static Rect b() {
        return new Rect(0, 0, k / 2, l / 2);
    }

    public static Rect c() {
        int i = l;
        return new Rect(0, (i / 2) + 1, k / 2, i);
    }

    public static Rect d() {
        int i = k;
        int i2 = l;
        return new Rect((i / 2) + 1, (i2 / 2) + 1, i, i2);
    }

    public static DisplayMetrics h(Context context) {
        WindowManager windowManager = (WindowManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.d.e(windowManager.getDefaultDisplay(), displayMetrics);
        }
        return displayMetrics;
    }

    public static Rect g(PopupEntity popupEntity) {
        if (com.xunmeng.pinduoduo.popup.constant.a.c(popupEntity.getDisplayType())) {
            return new Rect(0, 0, k, l);
        }
        return e(popupEntity.getQuadrant());
    }

    public static int i(Context context) {
        return h(context).widthPixels;
    }

    public static int j(Context context) {
        return h(context).heightPixels;
    }
}

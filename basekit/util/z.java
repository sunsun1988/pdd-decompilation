package com.xunmeng.pinduoduo.basekit.util;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class z {
    private static Method c;
    private static Method d;
    private static Field e;
    private static int f;

    public static boolean a(Activity activity, boolean z) {
        return j(activity, z, true);
    }

    static {
        try {
            c = Activity.class.getMethod("setStatusBarDarkIcon", Integer.TYPE);
        } catch (NoSuchMethodException e2) {
            ThrowableExtension.printStackTrace(e2);
        }
        try {
            d = Activity.class.getMethod("setStatusBarDarkIcon", Boolean.TYPE);
        } catch (NoSuchMethodException e3) {
            ThrowableExtension.printStackTrace(e3);
        }
        try {
            e = WindowManager.LayoutParams.class.getField("statusBarColor");
        } catch (NoSuchFieldException e4) {
            ThrowableExtension.printStackTrace(e4);
        }
        try {
            f = View.class.getField("SYSTEM_UI_FLAG_LIGHT_STATUS_BAR").getInt(null);
        } catch (IllegalAccessException e5) {
            ThrowableExtension.printStackTrace(e5);
        } catch (NoSuchFieldException e6) {
            ThrowableExtension.printStackTrace(e6);
        }
    }

    public static void b(Window window, boolean z) {
        if (Build.VERSION.SDK_INT < 23) {
            g(window.getAttributes(), "MEIZU_FLAG_DARK_STATUS_BAR_ICON", z);
            return;
        }
        View decorView = window.getDecorView();
        if (decorView != null) {
            h(decorView, z);
            i(window, 0);
        }
    }

    private static boolean j(Activity activity, boolean z, boolean z2) {
        Method method = d;
        if (method != null) {
            try {
                method.invoke(activity, Boolean.valueOf(z));
            } catch (Exception e2) {
                ThrowableExtension.printStackTrace(e2);
                return false;
            }
        } else if (!z2) {
            return false;
        } else {
            b(activity.getWindow(), z);
        }
        return true;
    }

    private static boolean g(WindowManager.LayoutParams layoutParams, String str, boolean z) {
        int i;
        try {
            Field declaredField = layoutParams.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            int i2 = declaredField.getInt(layoutParams);
            Field declaredField2 = layoutParams.getClass().getDeclaredField("meizuFlags");
            declaredField2.setAccessible(true);
            int i3 = declaredField2.getInt(layoutParams);
            if (z) {
                i = i2 | i3;
            } else {
                i = (i2 ^ (-1)) & i3;
            }
            if (i3 != i) {
                declaredField2.setInt(layoutParams, i);
                return true;
            }
            return false;
        } catch (IllegalAccessException e2) {
            ThrowableExtension.printStackTrace(e2);
            return false;
        } catch (IllegalArgumentException e3) {
            ThrowableExtension.printStackTrace(e3);
            return false;
        } catch (NoSuchFieldException e4) {
            ThrowableExtension.printStackTrace(e4);
            return false;
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
            return false;
        }
    }

    private static void h(View view, boolean z) {
        int i;
        int systemUiVisibility = view.getSystemUiVisibility();
        if (z) {
            i = f | systemUiVisibility;
        } else {
            i = (f ^ (-1)) & systemUiVisibility;
        }
        if (i != systemUiVisibility) {
            view.setSystemUiVisibility(i);
        }
    }

    private static void i(Window window, int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Field field = e;
        if (field != null) {
            try {
                if (field.getInt(attributes) != i) {
                    e.set(attributes, Integer.valueOf(i));
                    window.setAttributes(attributes);
                }
            } catch (IllegalAccessException e2) {
                ThrowableExtension.printStackTrace(e2);
            }
        }
    }
}

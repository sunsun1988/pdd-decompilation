package com.xunmeng.pinduoduo.common.screenshot;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.h;
import com.xunmeng.pinduoduo.basekit.util.x;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static Point a(Context context) {
        int i;
        Point point = new Point();
        x a2 = h.a((WindowManager) l.P(context, "window"));
        Display a3 = a2.a();
        if (a3 != null) {
            if (Build.VERSION.SDK_INT >= 17) {
                a2.d(point);
            } else {
                try {
                    int i2 = 0;
                    Method method = Display.class.getMethod("getRawWidth", new Class[0]);
                    Method method2 = Display.class.getMethod("getRawHeight", new Class[0]);
                    Object invoke = method.invoke(a3, new Object[0]);
                    Object invoke2 = method2.invoke(a3, new Object[0]);
                    if (invoke instanceof Integer) {
                        i = ((Integer) invoke).intValue();
                    } else {
                        i = 0;
                    }
                    if (invoke2 instanceof Integer) {
                        i2 = ((Integer) invoke2).intValue();
                    }
                    point.set(i, i2);
                } catch (Exception e) {
                    point.set(a3.getWidth(), a3.getHeight());
                    Logger.i("ScreenUtils", e);
                }
            }
        }
        return point;
    }
}

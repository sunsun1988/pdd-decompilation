package com.xunmeng.pinduoduo.goods.util.b;

import android.app.Activity;
import android.content.Context;
import com.xunmeng.pinduoduo.basekit.c.b;
import com.xunmeng.pinduoduo.basekit.c.d;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.a.c;
import com.xunmeng.pinduoduo.goods.util.n;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static int c(Context context) {
        if (context == null) {
            return 0;
        }
        double displayWidth = ScreenUtil.getDisplayWidth(context);
        Double.isNaN(displayWidth);
        return (int) (displayWidth * 0.6d);
    }

    @Deprecated
    public static boolean a(Context context) {
        if (c.b() || !n.a(context)) {
            return false;
        }
        int displayWidth = ScreenUtil.getDisplayWidth(context);
        int displayHeight = ScreenUtil.getDisplayHeight(context);
        double d = displayWidth;
        Double.isNaN(d);
        double d2 = displayHeight;
        Double.isNaN(d2);
        if ((d * 1.0d) / d2 < 0.8500000238418579d) {
            return false;
        }
        return true;
    }

    public static boolean b(Context context) {
        Activity c;
        if (!c.b() || !n.a(context) || (c = n.c(context)) == null) {
            return false;
        }
        if (c.d()) {
            return b.a(c);
        }
        if (!b.a(c) && !d.a()) {
            return false;
        }
        return true;
    }
}

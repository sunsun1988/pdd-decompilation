package com.xunmeng.pinduoduo.image_search.h;

import android.view.ViewConfiguration;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static final float b = ViewConfiguration.getScrollFriction();
    private static final float c = ((NewBaseApplication.getContext().getResources().getDisplayMetrics().density * 386.0878f) * 160.0f) * 0.84f;
    private static float d = (float) (Math.log(0.78d) / Math.log(0.9d));

    public static double a(int i) {
        double e = e(i);
        float f = d;
        double d2 = f;
        Double.isNaN(d2);
        double d3 = b * c;
        double d4 = f;
        Double.isNaN(d4);
        double exp = Math.exp((d4 / (d2 - 1.0d)) * e);
        Double.isNaN(d3);
        return d3 * exp;
    }

    private static double e(int i) {
        return Math.log((Math.abs(i) * 0.35f) / (b * c));
    }
}

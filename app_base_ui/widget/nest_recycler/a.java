package com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler;

import android.content.Context;
import android.view.ViewConfiguration;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static float c = (float) (Math.log(0.78d) / Math.log(0.9d));
    private static float d = ViewConfiguration.getScrollFriction();
    private static float e;

    private double g(double d2) {
        double d3 = c;
        Double.isNaN(d3);
        double d4 = d * e;
        Double.isNaN(d4);
        double log = (d3 - 1.0d) * Math.log(d2 / d4);
        double d5 = c;
        Double.isNaN(d5);
        return log / d5;
    }

    public a(Context context) {
        e = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
    }

    private double f(int i) {
        return Math.log((Math.abs(i) * 0.35f) / (d * e));
    }

    public double a(int i) {
        double f = f(i);
        float f2 = c;
        double d2 = f2;
        double d3 = f2;
        Double.isNaN(d3);
        Double.isNaN(d2);
        double exp = Math.exp(f * (d2 / (d3 - 1.0d)));
        double d4 = d * e;
        Double.isNaN(d4);
        return exp * d4;
    }

    public int b(double d2) {
        double exp = Math.exp(g(d2));
        double d3 = d;
        Double.isNaN(d3);
        double d4 = exp * d3;
        double d5 = e;
        Double.isNaN(d5);
        return Math.abs((int) ((d4 * d5) / 0.3499999940395355d));
    }
}

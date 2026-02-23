package com.xunmeng.pinduoduo.address.lbs.location;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static double f6150a = 3.141592653589793d;
    public static double b = 52.35987755982988d;
    public static double c = 6378245.0d;
    public static double d = 0.006693421622965943d;

    public static boolean g(double d2, double d3) {
        return d3 < 72.004d || d3 > 137.8347d || d2 < 0.8293d || d2 > 55.8271d;
    }

    public static double e(double d2, double d3) {
        double d4 = d2 * 2.0d;
        return (-100.0d) + d4 + (d3 * 3.0d) + (d3 * 0.2d * d3) + (0.1d * d2 * d3) + (Math.sqrt(Math.abs(d2)) * 0.2d) + ((((Math.sin((d2 * 6.0d) * f6150a) * 20.0d) + (Math.sin(d4 * f6150a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(f6150a * d3) * 20.0d) + (Math.sin((d3 / 3.0d) * f6150a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d3 / 12.0d) * f6150a) * 160.0d) + (Math.sin((d3 * f6150a) / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
    }

    public static double[] h(double d2, double d3) {
        if (g(d2, d3)) {
            return new double[]{d2, d3};
        }
        double d4 = d3 - 105.0d;
        double d5 = d2 - 35.0d;
        double e = e(d4, d5);
        double f = f(d4, d5);
        double d6 = (d2 / 180.0d) * f6150a;
        double sin = Math.sin(d6);
        double d7 = 1.0d - ((d * sin) * sin);
        double sqrt = Math.sqrt(d7);
        double d8 = c;
        return new double[]{d2 + ((e * 180.0d) / ((((1.0d - d) * d8) / (d7 * sqrt)) * f6150a)), d3 + ((f * 180.0d) / (((d8 / sqrt) * Math.cos(d6)) * f6150a))};
    }

    public static double f(double d2, double d3) {
        double d4 = d2 * 0.1d;
        return d2 + 300.0d + (d3 * 2.0d) + (d4 * d2) + (d4 * d3) + (Math.sqrt(Math.abs(d2)) * 0.1d) + ((((Math.sin((6.0d * d2) * f6150a) * 20.0d) + (Math.sin((d2 * 2.0d) * f6150a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(f6150a * d2) * 20.0d) + (Math.sin((d2 / 3.0d) * f6150a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d2 / 12.0d) * f6150a) * 150.0d) + (Math.sin((d2 / 30.0d) * f6150a) * 300.0d)) * 2.0d) / 3.0d);
    }
}

package com.xunmeng.pinduoduo.share.d;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    double f20742a;
    double b;
    double c;
    double d;

    public boolean e() {
        if (Double.isNaN(this.f20742a) && Double.isNaN(this.b) && Double.isNaN(this.c) && Double.isNaN(this.d)) {
            return true;
        }
        return false;
    }

    public boolean f() {
        double d = this.f20742a;
        if (d >= 0.0d && d <= 1.0d) {
            double d2 = this.b;
            if (d2 >= 0.0d && d2 <= 1.0d) {
                double d3 = this.c;
                if (d3 > 0.0d && d3 <= 1.0d) {
                    double d4 = this.d;
                    if (d4 > 0.0d && d4 <= 1.0d && d + d3 <= 1.0d && d2 + d4 <= 1.0d) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public l(double d, double d2, double d3, double d4) {
        this.f20742a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
    }
}

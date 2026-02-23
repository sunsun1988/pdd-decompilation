package com.xunmeng.pinduoduo.m2.core.a;

import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.TimeZone;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    static int f17251a = 86400000;
    static int b = 24;
    static int c = 60;
    static int d = 60;
    static int e = 1000;
    static int f = 60000;
    static int g = 3600000;
    static int[] h = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    static String[] i = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
    static String[] j = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    static String k = "[[DateValue]]";

    public static void m(com.xunmeng.el.v8.core.f fVar) {
        long bu = ar.n(0, fVar).bu();
        boolean bq = ar.n(1, fVar).bq();
        TimeZone timeZone = TimeZone.getDefault();
        if (!bq) {
            bu -= timeZone.getRawOffset();
        }
        ar.c(timeZone.getOffset(bu), fVar);
    }

    public static void o(com.xunmeng.el.v8.core.f fVar) {
        ar.d(C(ar.n(0, fVar).br()), fVar);
    }

    public static void p(com.xunmeng.el.v8.core.f fVar) {
        double br = ar.n(0, fVar).br();
        if (ar.m(fVar) > 1) {
            ah n = ar.n(1, fVar);
            if (n.aF != 7 && n.aF != 10) {
                ar.d(D(br, n.br()), fVar);
                return;
            }
        }
        ar.d(E(br), fVar);
    }

    public static void q(com.xunmeng.el.v8.core.f fVar) {
        double br = ar.n(0, fVar).br();
        if (ar.m(fVar) > 1) {
            ah n = ar.n(1, fVar);
            if (n.aF != 7 && n.aF != 10) {
                ar.d(A(br, n.br()), fVar);
                return;
            }
        }
        ar.d(B(br), fVar);
    }

    public static void r(com.xunmeng.el.v8.core.f fVar) {
        ar.d(w(ar.n(0, fVar).br()), fVar);
    }

    public static void s(com.xunmeng.el.v8.core.f fVar) {
        ar.d(x(ar.n(0, fVar).br()), fVar);
    }

    public static void t(com.xunmeng.el.v8.core.f fVar) {
        ar.d(y(ar.n(0, fVar).br(), ar.n(1, fVar).br(), ar.n(2, fVar).br()), fVar);
    }

    public static double v(double d2) {
        double d3 = f17251a;
        Double.isNaN(d3);
        return Math.floor(d2 / d3);
    }

    public static double x(double d2) {
        int i2;
        int i3;
        int i4 = 1;
        if (d2 % 4.0d == 0.0d) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i5 = i2 + 365;
        if (d2 % 100.0d == 0.0d) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i6 = i5 - i3;
        if (d2 % 400.0d != 0.0d) {
            i4 = 0;
        }
        return i6 + i4;
    }

    public static double A(double d2, double d3) {
        double z = z(d2, d3);
        int i2 = 0;
        while (true) {
            int[] iArr = h;
            if (i2 >= iArr.length) {
                break;
            }
            int i3 = iArr[i2];
            if (i2 == 1) {
                double d4 = i3;
                Double.isNaN(d4);
                i3 = (int) (d4 + (x(d3) - 365.0d));
            }
            double d5 = i3;
            if (z < d5) {
                break;
            }
            Double.isNaN(d5);
            z -= d5;
            i2++;
        }
        return z + 1.0d;
    }

    public static double B(double d2) {
        double C = C(d2);
        double z = z(d2, C);
        int i2 = 0;
        while (true) {
            int[] iArr = h;
            if (i2 >= iArr.length) {
                break;
            }
            int i3 = iArr[i2];
            if (i2 == 1) {
                double d3 = i3;
                Double.isNaN(d3);
                i3 = (int) (d3 + (x(C) - 365.0d));
            }
            double d4 = i3;
            if (z < d4) {
                break;
            }
            Double.isNaN(d4);
            z -= d4;
            i2++;
        }
        return z + 1.0d;
    }

    public static double C(double d2) {
        if (!h.c(d2)) {
            return d2;
        }
        double d3 = f17251a;
        Double.isNaN(d3);
        double floor = Math.floor(d2 / d3);
        double floor2 = Math.floor((10000.0d * floor) / 3652425.0d) + 1970.0d;
        while (true) {
            double w = floor - w(floor2);
            if (w < 0.0d) {
                floor2 -= 1.0d;
                x(floor2);
            } else if (w < x(floor2)) {
                return floor2;
            } else {
                floor2 += 1.0d;
            }
        }
    }

    public static double D(double d2, double d3) {
        if (!h.c(d2)) {
            return d2;
        }
        double z = z(d2, d3);
        int i2 = 0;
        while (true) {
            int[] iArr = h;
            if (i2 >= iArr.length) {
                break;
            }
            int i3 = iArr[i2];
            if (i2 == 1) {
                double d4 = i3;
                Double.isNaN(d4);
                i3 = (int) (d4 + (x(d3) - 365.0d));
            }
            double d5 = i3;
            if (z < d5) {
                break;
            }
            Double.isNaN(d5);
            z -= d5;
            i2++;
        }
        return i2;
    }

    public static double E(double d2) {
        if (!h.c(d2)) {
            return d2;
        }
        double C = C(d2);
        double z = z(d2, C);
        int i2 = 0;
        while (true) {
            int[] iArr = h;
            if (i2 >= iArr.length) {
                break;
            }
            int i3 = iArr[i2];
            if (i2 == 1) {
                double d3 = i3;
                Double.isNaN(d3);
                i3 = (int) (d3 + (x(C) - 365.0d));
            }
            double d4 = i3;
            if (z < d4) {
                break;
            }
            Double.isNaN(d4);
            z -= d4;
            i2++;
        }
        return i2;
    }

    public static void n(com.xunmeng.el.v8.core.f fVar) {
        ar.c(System.currentTimeMillis(), fVar);
    }

    public static double u(double d2) {
        if (!h.c(d2)) {
            return d2;
        }
        if (d2 < 0.0d) {
            return -Math.floor(Math.abs(d2));
        }
        return Math.floor(d2);
    }

    public static double y(double d2, double d3, double d4) {
        double d5;
        if (!h.c(d2) || !h.c(d3) || !h.c(d4)) {
            return Double.NaN;
        }
        double u = u(d2);
        double u2 = u(d3);
        double u3 = u(d4);
        double floor = u + Math.floor(u2 / 12.0d);
        int i2 = (u2 > 0.0d ? 1 : (u2 == 0.0d ? 0 : -1));
        double d6 = u2 % 12.0d;
        if (i2 < 0) {
            d6 += 12.0d;
        }
        if (!h.c(floor)) {
            return Double.NaN;
        }
        double d7 = 0L;
        double w = w(floor);
        Double.isNaN(d7);
        long j2 = (long) (d7 + w);
        for (int i3 = 0; i3 < d6; i3++) {
            long j3 = h[i3];
            if (i3 == 1) {
                double d8 = j3;
                Double.isNaN(d8);
                j3 = (long) (d8 + (x(floor) - 365.0d));
            }
            j2 += j3;
        }
        Double.isNaN(j2);
        return (long) (d5 + (u3 - 1.0d));
    }

    public static double z(double d2, double d3) {
        return v(d2) - w(d3);
    }

    public static double w(double d2) {
        return ((((d2 - 1970.0d) * 365.0d) + Math.floor((d2 - 1969.0d) / 4.0d)) - Math.floor((d2 - 1901.0d) / 100.0d)) + Math.floor((d2 - 1601.0d) / 400.0d);
    }

    public static void l() {
    }
}

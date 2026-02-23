package com.xunmeng.pinduoduo.power_monitor.data;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends n {
    private static double h;
    @SerializedName("power")

    /* renamed from: a  reason: collision with root package name */
    public int f19540a;

    public static int d(double d) {
        return (int) ((d * 100.0d) / i());
    }

    private static double i() {
        if (h <= 0.0d) {
            h = com.xunmeng.pinduoduo.power_monitor.e.a.a().n() * 5.0d;
        }
        return h;
    }

    public void e(g gVar) {
        this.g += gVar.g;
        this.f19540a += gVar.f19540a;
    }

    @Override // com.xunmeng.pinduoduo.power_monitor.data.n
    public String toString() {
        return "{name='" + this.f + "', count=" + this.g + ", power=" + this.f19540a + '}';
    }

    public g(String str, int i, int i2) {
        super(str, i);
        this.f19540a = i2;
    }

    public static g b(String str, int i, double d, int i2) {
        int d2 = d(d);
        if (d2 >= i2 && d2 > 0) {
            return new g(str, i, d2);
        }
        return null;
    }

    public static boolean c(double d, int i) {
        int d2 = d(d);
        if (d2 > 0 && d2 >= i) {
            return true;
        }
        return false;
    }
}

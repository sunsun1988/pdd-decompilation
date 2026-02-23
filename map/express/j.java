package com.xunmeng.pinduoduo.map.express;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {
    public static double[][] a(double[][] dArr, double d) {
        return b(dArr, d * d);
    }

    public static double[][] b(double[][] dArr, double d) {
        int i;
        Integer num;
        int length = dArr.length;
        Integer[] numArr = new Integer[length];
        Integer num2 = 0;
        Integer valueOf = Integer.valueOf(length - 1);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int b = p.b(num2);
        int i2 = 1;
        numArr[p.b(valueOf)] = 1;
        numArr[b] = 1;
        int i3 = 0;
        while (valueOf != null) {
            double d2 = 0.0d;
            for (int b2 = p.b(num2) + i2; b2 < p.b(valueOf); b2++) {
                double c = c(dArr[b2], dArr[p.b(num2)], dArr[p.b(valueOf)]);
                if (c > d2) {
                    i3 = b2;
                    d2 = c;
                }
            }
            if (d2 > d) {
                numArr[i3] = 1;
                arrayList.add(num2);
                arrayList2.add(Integer.valueOf(i3));
                arrayList.add(Integer.valueOf(i3));
                arrayList2.add(valueOf);
            }
            if (l.v(arrayList) > 0) {
                i = 1;
                num = (Integer) arrayList.remove(l.v(arrayList) - 1);
            } else {
                i = 1;
                num = null;
            }
            if (l.v(arrayList2) > 0) {
                valueOf = (Integer) arrayList2.remove(l.v(arrayList2) - i);
                num2 = num;
            } else {
                num2 = num;
                valueOf = null;
            }
            i2 = 1;
        }
        for (int i4 = 0; i4 < length; i4++) {
            if (numArr[i4] != null) {
                arrayList3.add(new double[]{l.e(dArr[i4], 0), l.e(dArr[i4], 1), i4});
            }
        }
        return (double[][]) arrayList3.toArray((double[][]) Array.newInstance(double.class, l.v(arrayList3), 3));
    }

    public static double c(double[] dArr, double[] dArr2, double[] dArr3) {
        double e = l.e(dArr2, 0);
        double e2 = l.e(dArr2, 1);
        double e3 = l.e(dArr3, 0) - e;
        double e4 = l.e(dArr3, 1) - e2;
        if (e3 != 0.0d || e4 != 0.0d) {
            double e5 = (((l.e(dArr, 0) - e) * e3) + ((l.e(dArr, 1) - e2) * e4)) / ((e3 * e3) + (e4 * e4));
            if (e5 > 1.0d) {
                e = l.e(dArr3, 0);
                e2 = l.e(dArr3, 1);
            } else if (e5 > 0.0d) {
                e += e3 * e5;
                e2 += e4 * e5;
            }
        }
        double e6 = l.e(dArr, 0) - e;
        double e7 = l.e(dArr, 1) - e2;
        return (e6 * e6) + (e7 * e7);
    }
}

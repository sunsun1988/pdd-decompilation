package com.xunmeng.pinduoduo.pxing.utils;

import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.Collection;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static int[] b(Collection<Integer> collection) {
        int i = 0;
        if (collection != null && !collection.isEmpty()) {
            int[] iArr = new int[collection.size()];
            for (Integer num : collection) {
                iArr[i] = p.b(num);
                i++;
            }
            return iArr;
        }
        return new int[0];
    }

    public static int a(Object obj, int i) {
        if (obj instanceof Integer) {
            return p.b((Integer) obj);
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (Exception unused) {
            return i;
        }
    }
}

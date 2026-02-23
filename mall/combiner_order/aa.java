package com.xunmeng.pinduoduo.mall.combiner_order;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aa {

    /* renamed from: a  reason: collision with root package name */
    public String f17468a;
    public boolean b;

    public static boolean c(List<aa> list, String str) {
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                aa aaVar = (aa) V.next();
                if (TextUtils.equals(aaVar.f17468a, str)) {
                    return aaVar.b;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean d(List<aa> list) {
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                if (((aa) V.next()).b) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public aa(String str, boolean z) {
        this.f17468a = str;
        this.b = z;
    }
}

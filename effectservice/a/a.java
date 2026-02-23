package com.xunmeng.pinduoduo.effectservice.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes4.dex */
public class a {
    private static final List<String> b = new ArrayList();

    public static List<String> a() {
        List<String> list = b;
        if (l.u(list) > 0) {
            return list;
        }
        return null;
    }
}

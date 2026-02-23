package com.xunmeng.pinduoduo.data_reporter.f;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.Gson;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static final Gson e = new Gson();

    public static String a(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            try {
                return e.toJson(map);
            } catch (Exception e2) {
                ThrowableExtension.printStackTrace(e2);
                return "{}";
            }
        }
        return "{}";
    }

    public static String b(List<com.xunmeng.pinduoduo.data_reporter.b.a> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < l.u(list); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(((com.xunmeng.pinduoduo.data_reporter.b.a) l.y(list, i)).d());
        }
        sb.append("]");
        return sb.toString();
    }

    public static List<String> c(List<com.xunmeng.pinduoduo.data_reporter.b.a> list) {
        ArrayList arrayList = new ArrayList(l.u(list));
        Iterator V = l.V(list);
        while (V.hasNext()) {
            arrayList.add(((com.xunmeng.pinduoduo.data_reporter.b.a) V.next()).a());
        }
        return arrayList;
    }

    public static String d(List<String> list) {
        if (list == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int u = l.u(list);
        sb.append("[");
        for (int i = 0; i < u; i++) {
            sb.append((String) l.y(list, i));
            if (i < u - 1) {
                sb.append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}

package com.xunmeng.pinduoduo.apm.common.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class l {
    private static boolean e(List<String> list, int i, List<String> list2) {
        int i2;
        int i3 = 0;
        while (i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(list2) && (i2 = i - i3) >= 0 && com.xunmeng.pinduoduo.aop_defensor.l.R((String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2), com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i3))) {
            i3++;
        }
        return i3 == com.xunmeng.pinduoduo.aop_defensor.l.u(list2);
    }

    public static List<String> a(List<String> list) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.StackUtils", "removeRecursion itemList size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(list));
            HashMap hashMap = new HashMap();
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1;
            while (u >= 0) {
                String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, u);
                int c = c(hashMap, str, 0);
                if (c < 2) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, str, Integer.valueOf(c + 1));
                    com.xunmeng.pinduoduo.aop_defensor.l.C(linkedList, 0, str);
                    u--;
                } else {
                    List<String> d = d(list, u, hashMap);
                    if (!d.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("removeRecursion recursionFrame is:\n");
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
                        while (V.hasNext()) {
                            sb.append((String) V.next());
                            sb.append("\n");
                        }
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.StackUtils", sb.toString());
                        int i = 0;
                        while (e(list, u, d)) {
                            i++;
                            u -= com.xunmeng.pinduoduo.aop_defensor.l.u(d);
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.C(linkedList, 0, com.xunmeng.pinduoduo.aop_defensor.h.h(".... %d more (%d StackTraceElements)", Integer.valueOf(i), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(d))));
                    }
                    hashMap.clear();
                }
            }
        }
        return linkedList;
    }

    public static String b(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb.append(stackTraceElement);
            sb.append("\n");
        }
        return sb.toString();
    }

    private static List<String> d(List<String> list, int i, Map<String, Integer> map) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (i < 0) {
                break;
            }
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            int c = c(map, str, 0);
            if (c == 2) {
                arrayList.add(str);
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, Integer.valueOf(c + 1));
                i--;
            } else if (c != 3) {
                arrayList.clear();
            }
        }
        return arrayList;
    }

    private static int c(Map<String, Integer> map, String str, int i) {
        if (map.containsKey(str)) {
            return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str));
        }
        return i;
    }
}
